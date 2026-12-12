package com.example.ventas.model

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "servicios")
class Servicio(
    @Id
    var tipo: String = "",
    var prestador: String = "",
    var porcentajeComision: Double = 0.0,
    var activo: Boolean = true
)
