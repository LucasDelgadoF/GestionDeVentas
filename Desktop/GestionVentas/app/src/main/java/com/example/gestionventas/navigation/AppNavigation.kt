package com.example.gestionventas.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.gestionventas.view.CapturaRespaldoScreen
import com.example.gestionventas.view.ComisionesScreen
import com.example.gestionventas.view.DetalleRevisionScreen
import com.example.gestionventas.view.DrawerMenu
import com.example.gestionventas.view.EscanerQrScreen
import com.example.gestionventas.view.ListaVentasScreen
import com.example.gestionventas.view.LoginScreen
import com.example.gestionventas.view.MuestraDatosScreen
import com.example.gestionventas.view.QrScannerScreen
import com.example.gestionventas.view.ResumenVentaScreen
import com.example.gestionventas.view.VentaFormScreen
import com.example.gestionventas.viewmodel.LoginViewModel
import com.example.gestionventas.viewmodel.QrViewModel
import com.example.gestionventas.viewmodel.VentaViewModel

@Composable
fun AppNavigation(
    qrViewModel: QrViewModel,
    hasCameraPermission: Boolean,
    onRequestPermission: () -> Unit
) {
    val navController = rememberNavController()
    val loginViewModel: LoginViewModel = viewModel()
    val ventaViewModel: VentaViewModel = viewModel()
    val usuario by ventaViewModel.usuario.collectAsState()

    NavHost(
        navController = navController,
        startDestination = "login",
        enterTransition = { slideInHorizontally(initialOffsetX = { it }) + fadeIn() },
        exitTransition = { slideOutHorizontally(targetOffsetX = { -it / 3 }) + fadeOut() },
        popEnterTransition = { slideInHorizontally(initialOffsetX = { -it / 3 }) + fadeIn() },
        popExitTransition = { slideOutHorizontally(targetOffsetX = { it }) + fadeOut() }
    ) {
        composable("login") {
            LoginScreen(vm = loginViewModel, onLoginOk = { u ->
                ventaViewModel.iniciarSesion(u)
                navController.navigate("DrawerMenu/${u.username}") {
                    popUpTo("login") { inclusive = true }
                    launchSingleTop = true
                }
            })
        }

        composable(
            route = "DrawerMenu/{username}",
            arguments = listOf(navArgument("username") { type = NavType.StringType })
        ) { backStackEntry ->
            val username = backStackEntry.arguments?.getString("username").orEmpty()
            DrawerMenu(username = username, navController = navController, vm = ventaViewModel)
        }

        composable(
            route = "muestraDatos/{username}",
            arguments = listOf(navArgument("username") { type = NavType.StringType })
        ) { backStackEntry ->
            val username = backStackEntry.arguments?.getString("username").orEmpty()
            val detalle = usuario?.let { "${it.nombre} · perfil ${it.perfil.name} · ${it.sucursal}" } ?: ""
            MuestraDatosScreen(
                username = username,
                detalle = detalle,
                navController = navController,
                onCerrarSesion = { ventaViewModel.cerrarSesion() }
            )
        }

        composable("lista") { ListaVentasScreen(navController, ventaViewModel) }
        composable("form") { VentaFormScreen(navController, ventaViewModel) }
        composable("resumen") { ResumenVentaScreen(navController, ventaViewModel) }
        composable(
            route = "revision/{id}",
            arguments = listOf(navArgument("id") { type = NavType.LongType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getLong("id") ?: 0L
            DetalleRevisionScreen(navController, ventaViewModel, id)
        }
        composable("comisiones") { ComisionesScreen(navController, ventaViewModel) }
        composable("camara") {
            CapturaRespaldoScreen(navController, ventaViewModel, hasCameraPermission, onRequestPermission)
        }
        composable("qr") {
            EscanerQrScreen(navController, ventaViewModel, hasCameraPermission, onRequestPermission)
        }
        composable("lectorQr") {
            QrScannerScreen(
                viewModel = qrViewModel,
                hasCameraPermission = hasCameraPermission,
                onRequestPermission = onRequestPermission
            )
        }
    }
}
