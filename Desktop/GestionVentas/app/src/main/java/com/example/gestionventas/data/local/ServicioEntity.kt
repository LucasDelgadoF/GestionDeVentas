package com.example.gestionventas.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "servicios")
data class ServicioEntity(
    @PrimaryKey val tipo: String,
    val prestador: String,
    val porcentajeComision: Double,
    val activo: Boolean = true
)
