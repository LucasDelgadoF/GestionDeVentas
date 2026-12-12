package com.example.gestionventas.model

data class VentaUiState(
    val id: Long = 0L,
    val tipoServicio: String = "",
    val fechaOperacion: String = "",
    val cliente: String = "",
    val monto: String = "",
    val codigoAutorizacion: String = "",
    val respaldoUri: String? = null,
    val estado: String = EstadoVenta.BORRADOR,
    val observaciones: String = "",
    val observacionRevision: String = "",
    val editable: Boolean = true,

    val tipoServicioError: String? = null,
    val fechaError: String? = null,
    val clienteError: String? = null,
    val montoError: String? = null,
    val codigoError: String? = null,
    val respaldoError: String? = null,

    val guardando: Boolean = false,
    val guardadoExitosamente: Boolean = false
)
