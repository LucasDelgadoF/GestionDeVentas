package com.example.gestionventas

import com.example.gestionventas.data.local.ServicioDao
import com.example.gestionventas.data.local.VentaDao
import com.example.gestionventas.data.local.VentaEntity
import com.example.gestionventas.data.remote.ApiException
import com.example.gestionventas.data.remote.HistorialDto
import com.example.gestionventas.data.remote.ServicioDto
import com.example.gestionventas.data.remote.VentaDto
import com.example.gestionventas.data.remote.VentasApi
import com.example.gestionventas.data.repository.VentaRepository
import com.example.gestionventas.model.EstadoVenta
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import java.io.IOException
import kotlinx.coroutines.test.runTest
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response

class VentaRepositoryTest {

    private val api = mockk<VentasApi>()
    private val dao = mockk<VentaDao>(relaxed = true)
    private val servicioDao = mockk<ServicioDao>(relaxed = true)
    private val repo = VentaRepository(api, dao, servicioDao)

    private fun dto(id: Long, estado: String = EstadoVenta.PENDIENTE) = VentaDto(
        id = id,
        tipoServicio = "Convenio dental",
        prestador = "Clinica Ficticia",
        fechaOperacion = "05/10/2026",
        cliente = "Cliente Ficticio",
        monto = 1000.0,
        codigoAutorizacion = "AUT-$id",
        estado = estado,
        vendedor = "vendedor1"
    )

    private fun entidad(id: Long = 0) = VentaEntity(
        id = id,
        tipoServicio = "Convenio dental",
        prestador = "Clinica Ficticia",
        fechaOperacion = "05/10/2026",
        cliente = "Cliente Ficticio",
        monto = 1000.0,
        codigoAutorizacion = "AUT-1",
        vendedor = "vendedor1"
    )

    private fun prepararSincronizacion(ventas: List<VentaDto>) {
        coEvery { api.servicios() } returns listOf(ServicioDto("Convenio dental", "Clinica Ficticia", 8.0))
        coEvery { api.ventas() } returns ventas
        coEvery { api.historial() } returns listOf(
            HistorialDto(id = 1, ventaId = 1, estadoAnterior = "-", estadoNuevo = EstadoVenta.PENDIENTE, accion = "Creacion", usuario = "vendedor1")
        )
    }

    private fun http(codigo: Int, cuerpo: String) =
        HttpException(Response.error<Any>(codigo, cuerpo.toResponseBody("application/json".toMediaType())))

    @Test
    fun sincronizarGuardaLoDelServidorEnRoom() = runTest {
        prepararSincronizacion(listOf(dto(1), dto(2)))

        repo.sincronizar()

        coVerify { servicioDao.upsertar(match { it.size == 1 }) }
        coVerify { dao.eliminarAusentes(listOf(1L, 2L)) }
        coVerify { dao.upsertarVentas(match { it.size == 2 }) }
        coVerify { dao.upsertarHistorial(match { it.size == 1 }) }
    }

    @Test
    fun sincronizarSinConexionLanzaApiException() = runTest {
        coEvery { api.servicios() } throws IOException("sin red")

        val error = try {
            repo.sincronizar()
            null
        } catch (e: ApiException) {
            e
        }

        assertNotNull(error)
        assertEquals("No hay conexión con el servidor", error!!.message)
        coVerify(exactly = 0) { dao.upsertarVentas(any()) }
    }

    @Test
    fun crearVentaEnviaAlServidorYSincroniza() = runTest {
        prepararSincronizacion(listOf(dto(7)))
        coEvery { api.crear(any()) } returns dto(7)

        val id = repo.crearVenta(entidad(), "vendedor1", "Creación de borrador")

        assertEquals(7L, id)
        coVerify { api.crear(match { it.usuario == "vendedor1" && it.accion == "Creación de borrador" }) }
        coVerify { api.ventas() }
    }

    @Test
    fun crearVentaConCodigoDuplicadoMuestraMensajeDelServidor() = runTest {
        coEvery { api.crear(any()) } throws http(409, "{\"message\":\"Este código de autorización ya está registrado\"}")

        val error = try {
            repo.crearVenta(entidad(), "vendedor1", "Creación")
            null
        } catch (e: ApiException) {
            e
        }

        assertNotNull(error)
        assertEquals("Este código de autorización ya está registrado", error!!.message)
        coVerify(exactly = 0) { api.ventas() }
    }

    @Test
    fun actualizarVentaEnviaPutConElIdYSincroniza() = runTest {
        prepararSincronizacion(listOf(dto(3, EstadoVenta.VALIDADA)))
        coEvery { api.actualizar(any(), any()) } returns dto(3, EstadoVenta.VALIDADA)

        repo.actualizarVenta(entidad(3).copy(estado = EstadoVenta.VALIDADA), "encargado", "Validación de la venta", "ok")

        coVerify { api.actualizar(3L, match { it.estado == EstadoVenta.VALIDADA && it.observacion == "ok" }) }
        coVerify { api.ventas() }
    }

    @Test
    fun eliminarVentaLlamaAlServidorYSincroniza() = runTest {
        prepararSincronizacion(emptyList())
        coEvery { api.eliminar(any()) } returns Unit

        repo.eliminarVenta(entidad(5))

        coVerify { api.eliminar(5L) }
        coVerify { dao.eliminarAusentes(emptyList()) }
    }

    @Test
    fun eliminarVentaValidadaPropagaErrorDelServidor() = runTest {
        coEvery { api.eliminar(any()) } throws http(409, "{\"message\":\"Una venta validada no puede eliminarse\"}")

        val error = try {
            repo.eliminarVenta(entidad(9))
            null
        } catch (e: ApiException) {
            e
        }

        assertEquals("Una venta validada no puede eliminarse", error!!.message)
    }

    @Test
    fun existeCodigoConsultaRoom() = runTest {
        coEvery { dao.contarCodigo("AUT-1", 0L) } returns 1
        coEvery { dao.contarCodigo("AUT-2", 0L) } returns 0

        assertTrue(repo.existeCodigo("AUT-1", 0L))
        assertFalse(repo.existeCodigo("AUT-2", 0L))
    }
}
