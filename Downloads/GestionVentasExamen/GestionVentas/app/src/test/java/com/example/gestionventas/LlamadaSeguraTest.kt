package com.example.gestionventas

import com.example.gestionventas.data.remote.ApiException
import com.example.gestionventas.data.remote.llamarApi
import com.example.gestionventas.data.remote.mensajeDeError
import java.io.IOException
import kotlinx.coroutines.test.runTest
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response

class LlamadaSeguraTest {

    private fun http(codigo: Int, cuerpo: String) =
        HttpException(Response.error<Any>(codigo, cuerpo.toResponseBody("application/json".toMediaType())))

    @Test
    fun devuelveElResultadoSiNoHayError() = runTest {
        assertEquals(42, llamarApi { 42 })
    }

    @Test
    fun ioExceptionSeTransformaEnApiException() = runTest {
        val error = try {
            llamarApi<Int> { throw IOException("sin red") }
            null
        } catch (e: ApiException) {
            e
        }

        assertEquals("No hay conexión con el servidor", error!!.message)
    }

    @Test
    fun httpExceptionEnLlamarApiSeTransformaEnApiException() = runTest {
        val error = try {
            llamarApi<Int> { throw http(400, "{\"message\":\"Datos inválidos\"}") }
            null
        } catch (e: ApiException) {
            e
        }

        assertEquals("Datos inválidos", error!!.message)
    }

    @Test
    fun usaElMensajeDelCuerpoDeLaRespuesta() {
        assertEquals("Venta no encontrada", mensajeDeError(http(404, "{\"message\":\"Venta no encontrada\"}")))
    }

    @Test
    fun sinMensajeUsaElCodigoHttp() {
        assertEquals("Error del servidor (500)", mensajeDeError(http(500, "no es json")))
    }
}
