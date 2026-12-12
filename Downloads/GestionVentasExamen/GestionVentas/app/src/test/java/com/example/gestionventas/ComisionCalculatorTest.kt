package com.example.gestionventas

import com.example.gestionventas.data.local.VentaEntity
import com.example.gestionventas.model.ComisionCalculator
import com.example.gestionventas.model.EstadoVenta
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ComisionCalculatorTest {

    private val porcentajes = mapOf("Convenio dental" to 8.0, "Servicio automotriz" to 6.0)

    private fun venta(id: Long, tipo: String, monto: Double, estado: String, vendedor: String = "vendedor1") =
        VentaEntity(
            id = id, tipoServicio = tipo, prestador = "P", fechaOperacion = "05/10/2026",
            cliente = "Cliente", monto = monto, codigoAutorizacion = "AUT-$id", estado = estado, vendedor = vendedor
        )

    @Test
    fun sinVentasTodoEsCero() {
        val r = ComisionCalculator.calcular(emptyList(), porcentajes)

        assertEquals(0, r.totalVentas)
        assertEquals(0.0, r.comisionTotal, 0.001)
        assertTrue(r.porVendedor.isEmpty())
    }

    @Test
    fun comisionSoloDeVentasValidadas() {
        val ventas = listOf(
            venta(1, "Convenio dental", 100000.0, EstadoVenta.VALIDADA),
            venta(2, "Servicio automotriz", 50000.0, EstadoVenta.PENDIENTE)
        )

        val r = ComisionCalculator.calcular(ventas, porcentajes)

        assertEquals(8000.0, r.comisionTotal, 0.001)
        assertEquals(100000.0, r.montoValidado, 0.001)
        assertEquals(1, r.validadas)
        assertEquals(1, r.pendientes)
    }

    @Test
    fun usaCincoPorCientoSiElTipoNoTienePorcentaje() {
        val r = ComisionCalculator.calcular(listOf(venta(1, "Otro", 10000.0, EstadoVenta.VALIDADA)), porcentajes)

        assertEquals(500.0, r.comisionTotal, 0.001)
    }

    @Test
    fun agrupaPorVendedorYCuentaEstados() {
        val ventas = listOf(
            venta(1, "Convenio dental", 100000.0, EstadoVenta.VALIDADA, "vendedor1"),
            venta(2, "Servicio automotriz", 50000.0, EstadoVenta.GESTIONADA, "vendedor2"),
            venta(3, "Convenio dental", 20000.0, EstadoVenta.OBSERVADA, "vendedor2"),
            venta(4, "Convenio dental", 20000.0, EstadoVenta.RECHAZADA, "vendedor1")
        )

        val r = ComisionCalculator.calcular(ventas, porcentajes)

        assertEquals(2, r.porVendedor.size)
        assertEquals("vendedor1", r.porVendedor[0].vendedor)
        assertEquals(3000.0, r.porVendedor[1].comision, 0.001)
        assertEquals(1, r.observadas)
        assertEquals(1, r.rechazadas)
        assertEquals(1, r.pendientesPrestador.size)
    }

    @Test
    fun borradorNoSumaComisionYCorregidaCuentaComoPendiente() {
        val ventas = listOf(
            venta(1, "Convenio dental", 50000.0, EstadoVenta.BORRADOR),
            venta(2, "Convenio dental", 40000.0, EstadoVenta.CORREGIDA)
        )

        val r = ComisionCalculator.calcular(ventas, porcentajes)

        assertEquals(2, r.totalVentas)
        assertEquals(1, r.pendientes)
        assertEquals(0, r.validadas)
        assertEquals(0.0, r.comisionTotal, 0.001)
        assertTrue(r.porVendedor.isEmpty())
    }

    @Test
    fun acumulaMultiplesVentasDelMismoVendedorYOrdenaAlfabeticamente() {
        val ventas = listOf(
            venta(1, "Convenio dental", 100000.0, EstadoVenta.VALIDADA, "zoe"),
            venta(2, "Servicio automotriz", 50000.0, EstadoVenta.GESTIONADA, "zoe"),
            venta(3, "Convenio dental", 10000.0, EstadoVenta.VALIDADA, "ana")
        )

        val r = ComisionCalculator.calcular(ventas, porcentajes)

        assertEquals(2, r.porVendedor.size)
        assertEquals("ana", r.porVendedor[0].vendedor)
        assertEquals(1, r.porVendedor[0].ventasValidadas)
        assertEquals(800.0, r.porVendedor[0].comision, 0.001)

        assertEquals("zoe", r.porVendedor[1].vendedor)
        assertEquals(2, r.porVendedor[1].ventasValidadas)
        assertEquals(150000.0, r.porVendedor[1].montoTotal, 0.001)
        assertEquals(11000.0, r.porVendedor[1].comision, 0.001)

        assertEquals(11800.0, r.comisionTotal, 0.001)
        assertEquals(2, r.pendientesPrestador.size)
        assertTrue(r.pendientesPrestador.all { it.estado == EstadoVenta.VALIDADA })
    }
}
