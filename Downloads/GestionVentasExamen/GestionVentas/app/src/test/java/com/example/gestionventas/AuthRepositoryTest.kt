package com.example.gestionventas

import com.example.gestionventas.data.remote.ApiException
import com.example.gestionventas.data.remote.UsuarioDto
import com.example.gestionventas.data.remote.UsuariosApi
import com.example.gestionventas.data.repository.AuthRepository
import com.example.gestionventas.model.Credential
import com.example.gestionventas.model.Perfil
import io.mockk.coEvery
import io.mockk.mockk
import java.io.IOException
import kotlinx.coroutines.test.runTest
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response

class AuthRepositoryTest {

    private val api = mockk<UsuariosApi>()
    private val repo = AuthRepository(api)

    private fun http(codigo: Int) =
        HttpException(Response.error<Any>(codigo, "{}".toResponseBody("application/json".toMediaType())))

    @Test
    fun loginCorrectoDevuelveElUsuarioConSuPerfil() = runTest {
        coEvery { api.login(any()) } returns UsuarioDto("encargado", "Encargado", "ENCARGADO", "Casa Matriz")

        val usuario = repo.login(Credential("encargado", "enc123"))

        assertNotNull(usuario)
        assertEquals(Perfil.ENCARGADO, usuario!!.perfil)
        assertEquals("encargado", usuario.username)
    }

    @Test
    fun credencialesInvalidasDevuelvenNull() = runTest {
        coEvery { api.login(any()) } throws http(401)

        assertNull(repo.login(Credential("encargado", "mala")))
    }

    @Test
    fun errorDelServidorLanzaApiException() = runTest {
        coEvery { api.login(any()) } throws http(500)

        val error = try {
            repo.login(Credential("encargado", "enc123"))
            null
        } catch (e: ApiException) {
            e
        }

        assertEquals("Error del servidor (500)", error!!.message)
    }

    @Test
    fun sinConexionLanzaApiException() = runTest {
        coEvery { api.login(any()) } throws IOException("sin red")

        val error = try {
            repo.login(Credential("encargado", "enc123"))
            null
        } catch (e: ApiException) {
            e
        }

        assertEquals("No hay conexión con el servidor", error!!.message)
    }
}
