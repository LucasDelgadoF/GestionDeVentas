package com.example.gestionventas.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gestionventas.viewmodel.VentaViewModel

@Composable
fun ResumenVentaScreen(navController: NavController, vm: VentaViewModel) {
    val estado by vm.estado.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text("Resumen de la venta", style = MaterialTheme.typography.headlineMedium)
        EstadoChip(estado.estado)
        Text("Tipo de servicio: ${estado.tipoServicio}")
        Text("Fecha de operación: ${estado.fechaOperacion}")
        Text("Cliente (ficticio): ${estado.cliente}")
        Text("Monto: ${formatoMonto(estado.monto.replace(",", ".").toDoubleOrNull() ?: 0.0)}")
        Text("Código de autorización: ${estado.codigoAutorizacion}")
        if (estado.observaciones.isNotBlank()) Text("Observaciones: ${estado.observaciones}")
        Text("Respaldo fotográfico:", style = MaterialTheme.typography.titleSmall)
        RespaldoImage(estado.respaldoUri)

        Button(
            onClick = {
                navController.navigate("lista") {
                    popUpTo("DrawerMenu/{username}") { inclusive = false }
                    launchSingleTop = true
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ir a mis ventas")
        }
    }
}
