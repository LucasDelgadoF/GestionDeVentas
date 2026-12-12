package com.example.ventas.service

import com.example.ventas.dto.VentaRequest
import com.example.ventas.model.EstadosVenta
import com.example.ventas.model.Historial
import com.example.ventas.model.Servicio
import com.example.ventas.model.Venta
import com.example.ventas.repository.HistorialRepository
import com.example.ventas.repository.ServicioRepository
import com.example.ventas.repository.VentaRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException

@Service
class VentaService(
    private val ventas: VentaRepository,
    private val historial: HistorialRepository,
    private val catalogo: ServicioRepository
) {

    fun listar(): List<Venta> = ventas.findAllByOrderByFechaActualizacionDesc()

    fun obtener(id: Long): Venta =
        ventas.findById(id).orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Venta no encontrada") }

    fun historialDe(id: Long): List<Historial> = historial.findByVentaIdOrderByFechaHoraDesc(id)

    fun historialCompleto(): List<Historial> = historial.findAllByOrderByFechaHoraDesc()

    fun servicios(): List<Servicio> = catalogo.findByActivoTrueOrderByTipo()

    @Transactional
    fun crear(r: VentaRequest): Venta {
        if (ventas.existsByCodigoAutorizacion(r.codigoAutorizacion)) {
            throw ResponseStatusException(HttpStatus.CONFLICT, "Este código de autorización ya está registrado")
        }
        val guardada = ventas.save(copiar(Venta(), r))
        historial.save(
            Historial(
                ventaId = guardada.id,
                estadoAnterior = "-",
                estadoNuevo = guardada.estado,
                accion = r.accion,
                usuario = r.usuario,
                observacion = r.observacion
            )
        )
        return guardada
    }

    @Transactional
    fun actualizar(id: Long, r: VentaRequest): Venta {
        val actual = obtener(id)
        if (ventas.existsByCodigoAutorizacionAndIdNot(r.codigoAutorizacion, id)) {
            throw ResponseStatusException(HttpStatus.CONFLICT, "Este código de autorización ya está registrado")
        }
        val estadoAnterior = actual.estado
        val guardada = ventas.save(copiar(actual, r))
        historial.save(
            Historial(
                ventaId = guardada.id,
                estadoAnterior = estadoAnterior,
                estadoNuevo = guardada.estado,
                accion = r.accion,
                usuario = r.usuario,
                observacion = r.observacion
            )
        )
        return guardada
    }

    @Transactional
    fun eliminar(id: Long) {
        val venta = obtener(id)
        if (!EstadosVenta.esEliminable(venta.estado)) {
            throw ResponseStatusException(HttpStatus.CONFLICT, "Una venta validada no puede eliminarse")
        }
        historial.deleteByVentaId(id)
        ventas.delete(venta)
    }

    private fun copiar(venta: Venta, r: VentaRequest): Venta {
        venta.tipoServicio = r.tipoServicio
        venta.prestador = r.prestador
        venta.fechaOperacion = r.fechaOperacion
        venta.cliente = r.cliente
        venta.monto = r.monto
        venta.codigoAutorizacion = r.codigoAutorizacion
        venta.respaldoUri = r.respaldoUri
        venta.estado = r.estado
        venta.observaciones = r.observaciones
        venta.vendedor = r.vendedor
        venta.observacionRevision = r.observacionRevision
        venta.revisadoPor = r.revisadoPor
        venta.fechaActualizacion = System.currentTimeMillis()
        return venta
    }
}
