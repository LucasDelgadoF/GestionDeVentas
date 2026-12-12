package com.example.ventas.model

object EstadosVenta {
    const val BORRADOR = "Borrador"
    const val PENDIENTE = "Pendiente de revisión"
    const val OBSERVADA = "Observada"
    const val CORREGIDA = "Corregida"
    const val VALIDADA = "Validada"
    const val RECHAZADA = "Rechazada"
    const val GESTIONADA = "Gestionada con el prestador"

    fun esEliminable(estado: String): Boolean = estado != VALIDADA && estado != GESTIONADA
}
