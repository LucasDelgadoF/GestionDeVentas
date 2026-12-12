package com.example.ventas.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "ventas")
class Venta(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,
    var tipoServicio: String = "",
    var prestador: String = "",
    var fechaOperacion: String = "",
    var cliente: String = "",
    var monto: Double = 0.0,
    @Column(unique = true, nullable = false)
    var codigoAutorizacion: String = "",
    @Column(length = 1000)
    var respaldoUri: String? = null,
    var estado: String = "Borrador",
    @Column(length = 1000)
    var observaciones: String = "",
    var vendedor: String = "",
    @Column(length = 1000)
    var observacionRevision: String = "",
    var revisadoPor: String? = null,
    var fechaActualizacion: Long = System.currentTimeMillis()
)
