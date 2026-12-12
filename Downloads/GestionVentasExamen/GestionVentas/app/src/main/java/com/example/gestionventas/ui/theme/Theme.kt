package com.example.gestionventas.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ColorEsquema = lightColorScheme(
    primary = AzulPrimario,
    onPrimary = Color.White,
    primaryContainer = AzulContenedor,
    onPrimaryContainer = AzulSobreContenedor,
    secondary = Ambar,
    tertiary = Verde,
    error = Rojo,
    background = FondoClaro,
    surface = Color.White,
    surfaceVariant = SuperficieVariante
)

@Composable
fun GestionVentasTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ColorEsquema,
        typography = Typography,
        content = content
    )
}
