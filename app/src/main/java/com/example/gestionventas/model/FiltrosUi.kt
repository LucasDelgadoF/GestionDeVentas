package com.example.gestionventas.model

data class FiltrosUi(
    val busqueda: String = "",
    val estado: String? = null,
    val vendedor: String? = null,
    val fecha: String = ""
)
