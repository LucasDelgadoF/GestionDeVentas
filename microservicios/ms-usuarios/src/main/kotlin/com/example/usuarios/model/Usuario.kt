package com.example.usuarios.model

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "usuarios")
class Usuario(
    @Id
    var username: String = "",
    var nombre: String = "",
    var perfil: String = "",
    var sucursal: String = "",
    var hashClave: String = "",
    var activo: Boolean = true
)
