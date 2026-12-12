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

    @Test fun tipoValidoDelCatalogo() = assertNull(VentaValidador.validarTipo("Convenio dental", TIPOS))
    @Test fun tipoFueraDelCatalogoEsInvalido() = assertNotNull(VentaValidador.validarTipo("Otro", TIPOS))

    @Test fun montoCeroEsInvalido() = assertNotNull(VentaValidador.validarMonto("0"))
    @Test fun montoNoNumericoEsInvalido() = assertNotNull(VentaValidador.validarMonto("abc"))
    @Test fun montoPositivoEsValido() = assertNull(VentaValidador.validarMonto("45000"))
    @Test fun codigoVacioEsInvalido() = assertNotNull(VentaValidador.validarCodigo(""))
    @Test fun codigoValido() = assertNull(VentaValidador.validarCodigo("AUT-1001"))
    @Test fun fechaInexistenteEsInvalida() = assertNotNull(VentaValidador.validarFecha("31/02/2026"))
    @Test fun fechaValida() = assertNull(VentaValidador.validarFecha("07/10/2026"))
    @Test fun tipoVacioEsInvalido() = assertNotNull(VentaValidador.validarTipo("", TIPOS))
    @Test fun respaldoObligatorioAlEnviar() {
        val e = VentaValidador.validar("Convenio dental", "07/10/2026", "Cliente Ficticio", "1000", "AUT-1", null, true, TIPOS)
        assertNotNull(e.respaldo)
    }

    @Test fun ventaValidadaNoSePuedeEliminar() = assertFalse(EstadoVenta.esEliminable(EstadoVenta.VALIDADA))
    @Test fun ventaGestionadaNoSePuedeEliminar() = assertFalse(EstadoVenta.esEliminable(EstadoVenta.GESTIONADA))
    @Test fun borradorSePuedeEliminar() = assertTrue(EstadoVenta.esEliminable(EstadoVenta.BORRADOR))
    @Test fun ventaObservadaSePuedeModificar() = assertTrue(EstadoVenta.esEditable(EstadoVenta.OBSERVADA))
    @Test fun ventaValidadaNoSePuedeModificar() = assertFalse(EstadoVenta.esEditable(EstadoVenta.VALIDADA))
}
