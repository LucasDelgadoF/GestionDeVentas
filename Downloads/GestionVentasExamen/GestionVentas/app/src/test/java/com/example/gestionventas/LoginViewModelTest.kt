package com.example.gestionventas

import android.app.Application
import com.example.gestionventas.data.remote.ApiException
import com.example.gestionventas.data.repository.AuthRepository
import com.example.gestionventas.model.Perfil
import com.example.gestionventas.model.Usuario
import com.example.gestionventas.viewmodel.LoginViewModel
import io.mockk.coEvery
import io.mockk.mockk
import io.mockk.mockkConstructor
import io.mockk.unmockkAll
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {

    private val dispatcher = StandardTestDispatcher()
    private val app = mockk<Application>(relaxed = true)

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
        mockkConstructor(AuthRepository::class)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
        unmockkAll()
    }

    @Test
    fun camposVaciosMuestranErroresYNoLlamanAlRepositorio() {
        val vm = LoginViewModel(app)
        var llamado = false

        vm.submit { llamado = true }

        assertNotNull(vm.estado.value.usernameError)
        assertNotNull(vm.estado.value.passwordError)
        assertFalse(llamado)
    }

    @Test
    fun loginExitosoInvocaCallbackYReiniciaEstado() = runTest {
        val usuarioEsperado = Usuario("vendedor1", "Vendedor Uno", Perfil.VENDEDOR, "Puente Alto")
        coEvery { anyConstructed<AuthRepository>().login(any()) } returns usuarioEsperado

        val vm = LoginViewModel(app)
        vm.onUsernameChange("  vendedor1 ")
        vm.onPasswordChange("1234")

        var recibido: Usuario? = null
        vm.submit { recibido = it }
        advanceUntilIdle()

        assertEquals(usuarioEsperado, recibido)
        assertEquals("", vm.estado.value.username)
        assertFalse(vm.estado.value.isLoading)
    }

    @Test
    fun credencialesInvalidasMuestranMensajeDeError() = runTest {
        coEvery { anyConstructed<AuthRepository>().login(any()) } returns null

        val vm = LoginViewModel(app)
        vm.onUsernameChange("vendedor1")
        vm.onPasswordChange("mala")

        vm.submit {}
        advanceUntilIdle()

        assertEquals("Credenciales inválidas", vm.estado.value.error)
        assertFalse(vm.estado.value.isLoading)
    }

    @Test
    fun errorDeRedMuestraMensajeDeApiException() = runTest {
        coEvery { anyConstructed<AuthRepository>().login(any()) } throws ApiException("No hay conexión con el servidor")

        val vm = LoginViewModel(app)
        vm.onUsernameChange("vendedor1")
        vm.onPasswordChange("1234")

        vm.submit {}
        advanceUntilIdle()

        assertEquals("No hay conexión con el servidor", vm.estado.value.error)
        assertFalse(vm.estado.value.isLoading)
    }
}
