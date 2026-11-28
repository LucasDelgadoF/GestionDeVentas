package com.example.gestionventas

import com.example.gestionventas.data.local.VentaEntity
import com.example.gestionventas.data.remote.HistorialDto
import com.example.gestionventas.data.remote.ServicioDto
import com.example.gestionventas.data.remote.UsuarioDto
import com.example.gestionventas.data.remote.VentaDto
import com.example.gestionventas.data.remote.toEntity
import com.example.gestionventas.data.remote.toModel
import com.example.gestionventas.data.remote.toRequest
import com.example.gestionventas.model.Perfil
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class MappersTest {

    @Test
    fun ventaDtoSeConvierteAEntidad() {
        val dto = VentaDto(
            id = 4, tipoServicio = "Convenio dental", prestador = "Clinica", fechaOperacion = "05/10/2026",
            cliente = "Cliente", monto = 45000.0, codigoAutorizacion = "AUT-1001", estado = "Borrador",
            vendedor = "vendedor1", fechaActualizacion = 123L
        )

        val entidad = dto.toEntity()

        assertEquals(4L, entidad.id)
        assertEquals("AUT-1001", entidad.codigoAutorizacion)
        assertEquals(45000.0, entidad.monto, 0.001)
        assertEquals(123L, entidad.fechaActualizacion)
        assertNull(entidad.respaldoUri)
    }

    @Test
    fun entidadSeConvierteARequestConUsuarioYAccion() {
        val entidad = VentaEntity(
            id = 2, tipoServicio = "Servicio automotriz", prestador = "Taller", fechaOperacion = "06/10/2026",
            cliente = "Cliente", monto = 78000.0, codigoAutorizacion = "AUT-1002", vendedor = "vendedor1"
        )

        val request = entidad.toRequest("vendedor1", "Envío a revisión", "detalle")

        assertEquals("AUT-1002", request.codigoAutorizacion)
        assertEquals("vendedor1", request.usuario)
        assertEquals("Envío a revisión", request.accion)
        assertEquals("detalle", request.observacion)
    }

    @Test
    fun historialYServicioSeConvierten() {
        val h = HistorialDto(
            id = 1, ventaId = 9, estadoAnterior = "-", estadoNuevo = "Borrador",
            accion = "Creación", usuario = "vendedor1", fechaHora = 55L
        ).toEntity()
        val s = ServicioDto("Convenio dental", "Clinica", 8.0).toEntity()

        assertEquals(9L, h.ventaId)
        assertEquals(55L, h.fechaHora)
        assertEquals(8.0, s.porcentajeComision, 0.001)
        assertEquals(true, s.activo)
    }

    @Test
    fun usuarioDtoSeConvierteAModeloConPerfil() {
        val u = UsuarioDto("vendedor1", "Vendedor Uno", "VENDEDOR", "Puente Alto").toModel()

        assertEquals(Perfil.VENDEDOR, u.perfil)
        assertEquals("Puente Alto", u.sucursal)
    }
}
