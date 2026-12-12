package com.example.ventas.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Positive
import jakarta.validation.constraints.Size

data class VentaRequest(
    @field:NotBlank(message = "El tipo de servicio es obligatorio")
    val tipoServicio: String = "",
    @field:NotBlank(message = "El prestador es obligatorio")
    val prestador: String = "",
    @field:NotBlank(message = "La fecha es obligatoria")
    val fechaOperacion: String = "",
    @field:Size(min = 3, message = "El cliente debe tener al menos 3 caracteres")
    val cliente: String = "",
    @field:Positive(message = "El monto debe ser mayor que 0")
    val monto: Double = 0.0,
    @field:Pattern(regexp = "^[A-Za-z0-9-]{4,20}$", message = "El código debe tener 4 a 20 letras, números o guiones")
    val codigoAutorizacion: String = "",
    val respaldoUri: String? = null,
    @field:NotBlank(message = "El estado es obligatorio")
    val estado: String = "",
    val observaciones: String = "",
    @field:NotBlank(message = "El vendedor es obligatorio")
    val vendedor: String = "",
    val observacionRevision: String = "",
    val revisadoPor: String? = null,
    @field:NotBlank(message = "El usuario que realiza la acción es obligatorio")
    val usuario: String = "",
    @field:NotBlank(message = "La acción es obligatoria")
    val accion: String = "",
    val observacion: String = ""
)
