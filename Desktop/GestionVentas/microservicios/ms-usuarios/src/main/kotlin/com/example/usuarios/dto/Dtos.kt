package com.example.usuarios.dto

import jakarta.validation.constraints.NotBlank

data class LoginRequest(
    @field:NotBlank(message = "El usuario es obligatorio")
    val username: String = "",
    @field:NotBlank(message = "La contraseña es obligatoria")
    val password: String = ""
)

data class UsuarioResponse(
    val username: String,
    val nombre: String,
    val perfil: String,
    val sucursal: String
)
