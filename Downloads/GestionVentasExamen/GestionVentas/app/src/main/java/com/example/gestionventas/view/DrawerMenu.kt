package com.example.gestionventas.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material.icons.filled.ListAlt
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.QueryStats
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gestionventas.model.Perfil
import com.example.gestionventas.viewmodel.VentaViewModel

@Composable
fun DrawerMenu(
    username: String,
    navController: NavController,
    vm: VentaViewModel
) {
    val usuario by vm.usuario.collectAsState()
    val esEncargado = usuario?.perfil == Perfil.ENCARGADO

    Column(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .background(MaterialTheme.colorScheme.primary)
                .padding(16.dp)
        ) {
            Text(
                text = "Menú · usuario $username",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.align(Alignment.BottomStart)
            )
        }

        LazyColumn(modifier = Modifier.weight(1f)) {
            item {
                NavigationDrawerItem(
                    label = { Text(if (esEncargado) "Ventas recibidas" else "Mis ventas") },
                    selected = false,
                    onClick = { navController.navigate("lista") },
                    icon = { Icon(if (esEncargado) Icons.Default.Inbox else Icons.Default.ListAlt, contentDescription = "Ventas") }
                )
            }
            if (!esEncargado) {
                item {
                    NavigationDrawerItem(
                        label = { Text("Registrar nueva venta") },
                        selected = false,
                        onClick = {
                            vm.nuevaVenta()
                            navController.navigate("form")
                        },
                        icon = { Icon(Icons.Default.AddCircle, contentDescription = "Nueva venta") }
                    )
                }
            }
            item {
                NavigationDrawerItem(
                    label = { Text("Indicadores y comisiones") },
                    selected = false,
                    onClick = { navController.navigate("comisiones") },
                    icon = { Icon(Icons.Default.QueryStats, contentDescription = "Comisiones") }
                )
            }
            item {
                NavigationDrawerItem(
                    label = { Text("Lector QR (demo de clase)") },
                    selected = false,
                    onClick = { navController.navigate("lectorQr") },
                    icon = { Icon(Icons.Default.QrCodeScanner, contentDescription = "Lector QR") }
                )
            }
            item {
                NavigationDrawerItem(
                    label = { Text("Mi sesión") },
                    selected = false,
                    onClick = { navController.navigate("muestraDatos/$username") },
                    icon = { Icon(Icons.Default.Person, contentDescription = "Sesión") }
                )
            }
            item {
                NavigationDrawerItem(
                    label = { Text("Cerrar sesión") },
                    selected = false,
                    onClick = {
                        vm.cerrarSesion()
                        navController.navigate("login") {
                            popUpTo(0) { inclusive = true }
                            launchSingleTop = true
                        }
                    },
                    icon = { Icon(Icons.Default.Logout, contentDescription = "Cerrar sesión") }
                )
            }
        }
    }
}
