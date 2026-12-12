package com.example.ventas.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "historial")
class Historial(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,
    var ventaId: Long = 0,
    var estadoAnterior: String = "",
    var estadoNuevo: String = "",
    var accion: String = "",
    var usuario: String = "",
    var fechaHora: Long = System.currentTimeMillis(),
    @Column(length = 1000)
    var observacion: String = ""
)
