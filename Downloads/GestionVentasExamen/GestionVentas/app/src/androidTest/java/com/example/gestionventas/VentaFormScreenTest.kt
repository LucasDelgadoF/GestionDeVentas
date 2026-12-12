package com.example.gestionventas

import android.app.Application
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import androidx.navigation.compose.rememberNavController
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.gestionventas.model.Perfil
import com.example.gestionventas.model.Usuario
import com.example.gestionventas.view.VentaFormScreen
import com.example.gestionventas.viewmodel.VentaViewModel
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class VentaFormScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    private fun crearViewModelConVendedor(): VentaViewModel {
        val app = ApplicationProvider.getApplicationContext<Application>()
        return VentaViewModel(app).apply {
            iniciarSesion(Usuario("vendedor1", "Vendedor Uno", Perfil.VENDEDOR, "Puente Alto"))
            nuevaVenta()
        }
    }

    @Test
    fun formularioNuevoMuestraTituloYBotonesEsperados() {
        val vm = crearViewModelConVendedor()

        composeRule.setContent {
            VentaFormScreen(navController = rememberNavController(), vm = vm)
        }

        composeRule.onNodeWithText("Nueva venta").assertIsDisplayed()
        composeRule.onNodeWithText("Guardar borrador", substring = true).performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("Enviar a revisión", substring = true).performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("Eliminar venta", substring = true).assertDoesNotExist()
    }

    @Test
    fun enviarFormularioVacioMuestraErroresIncluidoRespaldo() {
        val vm = crearViewModelConVendedor()

        composeRule.setContent {
            VentaFormScreen(navController = rememberNavController(), vm = vm)
        }

        composeRule.onNodeWithText("Enviar a revisión", substring = true)
            .performScrollTo()
            .performClick()

        composeRule.onNodeWithText("Seleccione un tipo de convenio o servicio").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("La fecha de operación es obligatoria").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("El cliente ficticio es obligatorio").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("El monto es obligatorio").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("El código de autorización es obligatorio").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("Adjunte un respaldo fotográfico ficticio para enviar").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun guardarBorradorVacioNoExigeRespaldo() {
        val vm = crearViewModelConVendedor()

        composeRule.setContent {
            VentaFormScreen(navController = rememberNavController(), vm = vm)
        }

        composeRule.onNodeWithText("Guardar borrador", substring = true)
            .performScrollTo()
            .performClick()

        composeRule.onNodeWithText("El cliente ficticio es obligatorio").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("Adjunte un respaldo fotográfico ficticio para enviar").assertDoesNotExist()
    }

    @Test
    fun camposFormateanCodigoAMayusculasYFiltranLetrasEnMonto() {
        val vm = crearViewModelConVendedor()

        composeRule.setContent {
            VentaFormScreen(navController = rememberNavController(), vm = vm)
        }

        composeRule.onNodeWithText("Monto ficticio").performScrollTo().performTextInput("abc45000")
        composeRule.onNodeWithText("Código de autorización ficticio").performScrollTo().performTextInput("aut-1001")

        composeRule.onNodeWithText("45000").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("AUT-1001").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun fechaInexistenteYMontoCeroMuestranErrorEspecifico() {
        val vm = crearViewModelConVendedor()

        composeRule.setContent {
            VentaFormScreen(navController = rememberNavController(), vm = vm)
        }

        composeRule.onNodeWithText("Fecha de operación (dd/MM/aaaa)").performScrollTo().performTextInput("31/02/2026")
        composeRule.onNodeWithText("Monto ficticio").performScrollTo().performTextInput("0")

        composeRule.onNodeWithText("Guardar borrador", substring = true)
            .performScrollTo()
            .performClick()

        composeRule.onNodeWithText("Fecha inexistente").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("El monto debe ser mayor que 0").performScrollTo().assertIsDisplayed()
    }
}
