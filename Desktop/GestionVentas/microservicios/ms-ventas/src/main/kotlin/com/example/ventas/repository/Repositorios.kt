package com.example.ventas.repository

import com.example.ventas.model.Historial
import com.example.ventas.model.Servicio
import com.example.ventas.model.Venta
import org.springframework.data.jpa.repository.JpaRepository

interface VentaRepository : JpaRepository<Venta, Long> {
    fun findAllByOrderByFechaActualizacionDesc(): List<Venta>
    fun existsByCodigoAutorizacion(codigoAutorizacion: String): Boolean
    fun existsByCodigoAutorizacionAndIdNot(codigoAutorizacion: String, id: Long): Boolean
}

interface HistorialRepository : JpaRepository<Historial, Long> {
    fun findAllByOrderByFechaHoraDesc(): List<Historial>
    fun findByVentaIdOrderByFechaHoraDesc(ventaId: Long): List<Historial>
    fun deleteByVentaId(ventaId: Long)
}

interface ServicioRepository : JpaRepository<Servicio, String> {
    fun findByActivoTrueOrderByTipo(): List<Servicio>
}
