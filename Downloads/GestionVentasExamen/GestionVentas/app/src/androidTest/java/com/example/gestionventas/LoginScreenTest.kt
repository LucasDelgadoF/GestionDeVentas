package com.example.gestionventas

import android.app.Application
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.gestionventas.model.Usuario
import com.example.gestionventas.view.LoginScreen
import com.example.gestionventas.viewmodel.LoginViewModel
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LoginScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    private fun sinAccion(@Suppress("UNUSED_PARAMETER") usuario: Usuario) = Unit

    private fun crearViewModel(): LoginViewModel {
        val app = ApplicationProvider.getApplicationContext<Application>()
        return LoginViewModel(app)
    }

    @Test
    fun muestraElementosPrincipalesDeLogin() {
        val vm = crearViewModel()

        composeRule.setContent {
            LoginScreen(vm = vm, onLoginOk = ::sinAccion)
        }

        composeRule.onNodeWithText("Gestión de Ventas").assertIsDisplayed()
        composeRule.onNodeWithText("¡Bienvenido!").assertIsDisplayed()
        composeRule.onNodeWithText("Usuario").assertIsDisplayed()
        composeRule.onNodeWithText("Contraseña").assertIsDisplayed()
        composeRule.onNodeWithText("Iniciar sesión").assertIsDisplayed()
    }

    @Test
    fun enviarCamposVaciosMuestraMensajesDeError() {
        val vm = crearViewModel()

        composeRule.setContent {
            LoginScreen(vm = vm, onLoginOk = ::sinAccion)
        }

        composeRule.onNodeWithText("Iniciar sesión").performClick()

        composeRule.onNodeWithText("Ingrese su usuario").assertIsDisplayed()
        composeRule.onNodeWithText("Ingrese su contraseña").assertIsDisplayed()
    }

    @Test
    fun escribirEnCamposLimpiaLosErroresDeValidacion() {
        val vm = crearViewModel()

        composeRule.setContent {
            LoginScreen(vm = vm, onLoginOk = ::sinAccion)
        }

        composeRule.onNodeWithText("Iniciar sesión").performClick()
        composeRule.onNodeWithText("Ingrese su usuario").assertIsDisplayed()

        composeRule.onNodeWithText("Usuario").performTextInput("vendedor1")
        composeRule.onNodeWithText("Contraseña").performTextInput("vend123")

        composeRule.onNodeWithText("Ingrese su usuario").assertDoesNotExist()
        composeRule.onNodeWithText("Ingrese su contraseña").assertDoesNotExist()
    }

    @Test
    fun botonVerYOcultarAlternaVisibilidadDeContrasena() {
        val vm = crearViewModel()

        composeRule.setContent {
            LoginScreen(vm = vm, onLoginOk = ::sinAccion)
        }

        composeRule.onNodeWithText("Ver").assertIsDisplayed().performClick()
        composeRule.onNodeWithText("Ocultar").assertIsDisplayed().performClick()
        composeRule.onNodeWithText("Ver").assertIsDisplayed()
    }
}
