package com.example.gestionventas

import com.example.gestionventas.model.EstadoVenta
import com.example.gestionventas.model.VentaValidador
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class VentaValidadorTest {

    private val TIPOS = listOf("Convenio dental", "Servicio automotriz")

    // --- Tipo de servicio ---
    @Test fun tipoValidoDelCatalogo() = assertNull(VentaValidador.validarTipo("Convenio dental", TIPOS))
    @Test fun tipoVacioEsInvalido() = assertNotNull(VentaValidador.validarTipo("", TIPOS))
    @Test fun tipoSoloEspaciosEsInvalido() = assertNotNull(VentaValidador.validarTipo("   ", TIPOS))
    @Test fun tipoFueraDelCatalogoEsInvalido() = assertNotNull(VentaValidador.validarTipo("Otro", TIPOS))

    // --- Fecha ---
    @Test fun fechaValida() = assertNull(VentaValidador.validarFecha("07/10/2026"))
    @Test fun fechaBisiestaValida() = assertNull(VentaValidador.validarFecha("29/02/2024"))
    @Test fun fechaBisiestaInvalida() = assertNotNull(VentaValidador.validarFecha("29/02/2026"))
    @Test fun fechaInexistenteEsInvalida() = assertNotNull(VentaValidador.validarFecha("31/02/2026"))
    @Test fun fechaVaciaEsInvalida() = assertNotNull(VentaValidador.validarFecha(""))
    @Test fun fechaFormatoIsoEsInvalida() = assertNotNull(VentaValidador.validarFecha("2026-10-07"))
    @Test fun fechaFuturaEsInvalida() = assertNotNull(VentaValidador.validarFecha("01/01/2099"))

    // --- Cliente ---
    @Test fun clienteValido() = assertNull(VentaValidador.validarCliente("Ana"))
    @Test fun clienteVacioEsInvalido() = assertNotNull(VentaValidador.validarCliente(""))
    @Test fun clienteMuyCortoEsInvalido() = assertNotNull(VentaValidador.validarCliente("Ab"))
    @Test fun clienteConEspaciosNoCumpleMinimo() = assertNotNull(VentaValidador.validarCliente("  A "))

    // --- Monto ---
    @Test fun montoPositivoEsValido() = assertNull(VentaValidador.validarMonto("45000"))
    @Test fun montoDecimalConComaEsValido() = assertNull(VentaValidador.validarMonto("1500,50"))
    @Test fun montoDecimalConPuntoEsValido() = assertNull(VentaValidador.validarMonto("1500.50"))
    @Test fun montoVacioEsInvalido() = assertNotNull(VentaValidador.validarMonto(""))
    @Test fun montoCeroEsInvalido() = assertNotNull(VentaValidador.validarMonto("0"))
    @Test fun montoNegativoEsInvalido() = assertNotNull(VentaValidador.validarMonto("-500"))
    @Test fun montoNoNumericoEsInvalido() = assertNotNull(VentaValidador.validarMonto("abc"))

    // --- Código de autorización ---
    @Test fun codigoValido() = assertNull(VentaValidador.validarCodigo("AUT-1001"))
    @Test fun codigoVacioEsInvalido() = assertNotNull(VentaValidador.validarCodigo(""))
    @Test fun codigoMuyCortoEsInvalido() = assertNotNull(VentaValidador.validarCodigo("A12"))
    @Test fun codigoMuyLargoEsInvalido() = assertNotNull(VentaValidador.validarCodigo("A".repeat(21)))
    @Test fun codigoConCaracteresEspecialesEsInvalido() = assertNotNull(VentaValidador.validarCodigo("AUT_1001!"))
    @Test fun codigoConEspaciosAlrededorEsValido() = assertNull(VentaValidador.validarCodigo("  AUT-1001  "))

    // --- Validación completa (borrador vs envío) ---
    @Test fun respaldoObligatorioAlEnviar() {
        val e = VentaValidador.validar("Convenio dental", "07/10/2026", "Cliente Ficticio", "1000", "AUT-1", null, true, TIPOS)
        assertNotNull(e.respaldo)
        assertTrue(e.hayErrores())
    }

    @Test fun borradorSinRespaldoEsValido() {
        val e = VentaValidador.validar("Convenio dental", "07/10/2026", "Cliente Ficticio", "1000", "AUT-1", null, false, TIPOS)
        assertNull(e.respaldo)
        assertFalse(e.hayErrores())
    }

    @Test fun envioConTodosLosCamposValidosNoTieneErrores() {
        val e = VentaValidador.validar("Convenio dental", "07/10/2026", "Cliente Ficticio", "1000", "AUT-1", "content://img/1", true, TIPOS)
        assertFalse(e.hayErrores())
    }

    // --- Reglas de EstadoVenta ---
    @Test fun estadosEditables() {
        assertTrue(EstadoVenta.esEditable(EstadoVenta.BORRADOR))
        assertTrue(EstadoVenta.esEditable(EstadoVenta.OBSERVADA))
        assertTrue(EstadoVenta.esEditable(EstadoVenta.PENDIENTE))
        assertTrue(EstadoVenta.esEditable(EstadoVenta.CORREGIDA))
        assertFalse(EstadoVenta.esEditable(EstadoVenta.VALIDADA))
        assertFalse(EstadoVenta.esEditable(EstadoVenta.RECHAZADA))
        assertFalse(EstadoVenta.esEditable(EstadoVenta.GESTIONADA))
    }

    @Test fun estadosEliminables() {
        assertTrue(EstadoVenta.esEliminable(EstadoVenta.BORRADOR))
        assertTrue(EstadoVenta.esEliminable(EstadoVenta.PENDIENTE))
        assertTrue(EstadoVenta.esEliminable(EstadoVenta.OBSERVADA))
        assertTrue(EstadoVenta.esEliminable(EstadoVenta.CORREGIDA))
        assertTrue(EstadoVenta.esEliminable(EstadoVenta.RECHAZADA))
        assertFalse(EstadoVenta.esEliminable(EstadoVenta.VALIDADA))
        assertFalse(EstadoVenta.esEliminable(EstadoVenta.GESTIONADA))
    }
}
