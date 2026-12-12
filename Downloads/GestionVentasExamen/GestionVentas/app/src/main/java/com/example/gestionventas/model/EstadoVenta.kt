package com.example.gestionventas.model

object EstadoVenta {
    const val BORRADOR = "Borrador"
    const val PENDIENTE = "Pendiente de revisión"
    const val OBSERVADA = "Observada"
    const val CORREGIDA = "Corregida"
    const val VALIDADA = "Validada"
    const val RECHAZADA = "Rechazada"
    const val GESTIONADA = "Gestionada con el prestador"

    val TODOS = listOf(BORRADOR, PENDIENTE, OBSERVADA, CORREGIDA, VALIDADA, RECHAZADA, GESTIONADA)

    val PARA_REVISAR = listOf(PENDIENTE, CORREGIDA)

    fun esEditable(estado: String): Boolean =
        estado == BORRADOR || estado == OBSERVADA || estado == PENDIENTE || estado == CORREGIDA

    fun esEliminable(estado: String): Boolean = estado != VALIDADA && estado != GESTIONADA
}
