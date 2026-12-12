package com.example.gestionventas.data.remote

data class LoginRequest(
    val username: String,
    val password: String
)

data class UsuarioDto(
    val username: String,
    val nombre: String,
    val perfil: String,
    val sucursal: String
)

data class ServicioDto(
    val tipo: String,
    val prestador: String,
    val porcentajeComision: Double,
    val activo: Boolean = true
)

data class VentaDto(
    val id: Long = 0,
    val tipoServicio: String,
    val prestador: String,
    val fechaOperacion: String,
    val cliente: String,
    val monto: Double,
    val codigoAutorizacion: String,
    val respaldoUri: String? = null,
    val estado: String,
    val observaciones: String = "",
    val vendedor: String,
    val observacionRevision: String = "",
    val revisadoPor: String? = null,
    val fechaActualizacion: Long = 0
)

data class VentaRequest(
    val tipoServicio: String,
    val prestador: String,
    val fechaOperacion: String,
    val cliente: String,
    val monto: Double,
    val codigoAutorizacion: String,
    val respaldoUri: String? = null,
    val estado: String,
    val observaciones: String = "",
    val vendedor: String,
    val observacionRevision: String = "",
    val revisadoPor: String? = null,
    val usuario: String,
    val accion: String,
    val observacion: String = ""
)

data class HistorialDto(
    val id: Long = 0,
    val ventaId: Long,
    val estadoAnterior: String,
    val estadoNuevo: String,
    val accion: String,
    val usuario: String,
    val fechaHora: Long = 0,
    val observacion: String = ""
)

data class ErrorDto(
    val message: String? = null
)

data class IndicadorDto(
    val valor: Double? = null
)

data class IndicadoresDto(
    val uf: IndicadorDto? = null,
    val dolar: IndicadorDto? = null
)
