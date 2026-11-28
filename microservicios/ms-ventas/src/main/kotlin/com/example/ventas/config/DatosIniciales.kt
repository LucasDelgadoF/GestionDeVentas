package com.example.ventas.config

import com.example.ventas.model.EstadosVenta
import com.example.ventas.model.Historial
import com.example.ventas.model.Servicio
import com.example.ventas.model.Venta
import com.example.ventas.repository.HistorialRepository
import com.example.ventas.repository.ServicioRepository
import com.example.ventas.repository.VentaRepository
import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component

@Component
class DatosIniciales(
    private val servicios: ServicioRepository,
    private val ventas: VentaRepository,
    private val historial: HistorialRepository
) : CommandLineRunner {

    override fun run(vararg args: String) {
        if (servicios.count() == 0L) {
            servicios.saveAll(
                listOf(
                    Servicio("Convenio dental", "Clínica Dental Ficticia", 8.0),
                    Servicio("Servicio automotriz", "Taller Automotriz Ficticio", 6.0),
                    Servicio("Servicio veterinario", "Veterinaria Ficticia", 7.0),
                    Servicio("Otros beneficios", "Prestador General Ficticio", 5.0)
                )
            )
        }
        if (ventas.count() == 0L) {
            sembrar("Convenio dental", "Clínica Dental Ficticia", "05/10/2026", "Cliente Ficticio Uno", 45000.0, "AUT-1001", EstadosVenta.BORRADOR, "vendedor1", "")
            sembrar("Servicio automotriz", "Taller Automotriz Ficticio", "06/10/2026", "Cliente Ficticio Dos", 78000.0, "AUT-1002", EstadosVenta.PENDIENTE, "vendedor1", "")
            sembrar("Servicio veterinario", "Veterinaria Ficticia", "07/10/2026", "Cliente Ficticio Tres", 32000.0, "AUT-1003", EstadosVenta.OBSERVADA, "vendedor1", "Respaldo poco legible, volver a adjuntar.")
            sembrar("Convenio dental", "Clínica Dental Ficticia", "08/10/2026", "Cliente Ficticio Cuatro", 51000.0, "AUT-2001", EstadosVenta.PENDIENTE, "vendedor2", "")
            sembrar("Otros beneficios", "Prestador General Ficticio", "09/10/2026", "Cliente Ficticio Cinco", 29000.0, "AUT-2002", EstadosVenta.VALIDADA, "vendedor2", "")
        }
    }

    private fun sembrar(
        tipo: String, prestador: String, fecha: String, cliente: String, monto: Double,
        codigo: String, estado: String, vendedor: String, observacionRevision: String
    ) {
        val revisada = estado == EstadosVenta.OBSERVADA || estado == EstadosVenta.VALIDADA
        val guardada = ventas.save(
            Venta(
                tipoServicio = tipo,
                prestador = prestador,
                fechaOperacion = fecha,
                cliente = cliente,
                monto = monto,
                codigoAutorizacion = codigo,
                estado = estado,
                vendedor = vendedor,
                observacionRevision = observacionRevision,
                revisadoPor = if (revisada) "encargado" else null
            )
        )
        historial.save(
            Historial(
                ventaId = guardada.id,
                estadoAnterior = "-",
                estadoNuevo = estado,
                accion = "Registro de datos de prueba",
                usuario = vendedor
            )
        )
    }
}
