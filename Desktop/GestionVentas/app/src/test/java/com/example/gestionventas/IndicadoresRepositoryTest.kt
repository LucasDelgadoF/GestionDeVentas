package com.example.gestionventas

import com.example.gestionventas.data.remote.ApiException
import com.example.gestionventas.data.remote.IndicadorDto
import com.example.gestionventas.data.remote.IndicadoresApi
import com.example.gestionventas.data.remote.IndicadoresDto
import com.example.gestionventas.data.repository.IndicadoresRepository
import io.mockk.coEvery
import io.mockk.mockk
import java.io.IOException
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class IndicadoresRepositoryTest {

    private val api = mockk<IndicadoresApi>()
    private val repo = IndicadoresRepository(api)

    @Test
    fun obtieneUfYDolarDeLaApiExterna() = runTest {
        coEvery { api.indicadores() } returns IndicadoresDto(IndicadorDto(39000.5), IndicadorDto(950.0))

        val resultado = repo.obtener()

        assertEquals(39000.5, resultado.uf!!, 0.001)
        assertEquals(950.0, resultado.dolar!!, 0.001)
    }

    @Test
    fun siFaltanIndicadoresDevuelveNull() = runTest {
        coEvery { api.indicadores() } returns IndicadoresDto()

        val resultado = repo.obtener()

        assertNull(resultado.uf)
        assertNull(resultado.dolar)
    }

    @Test
    fun sinConexionLanzaApiException() = runTest {
        coEvery { api.indicadores() } throws IOException("sin red")

        val error = try {
            repo.obtener()
            null
        } catch (e: ApiException) {
            e
        }

        assertEquals("No hay conexión con el servidor", error!!.message)
    }
}
