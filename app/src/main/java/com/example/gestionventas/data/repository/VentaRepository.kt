package com.example.gestionventas.data.repository

import com.example.gestionventas.data.local.HistorialEntity
import com.example.gestionventas.data.local.ServicioDao
import com.example.gestionventas.data.local.ServicioEntity
import com.example.gestionventas.data.local.VentaDao
import com.example.gestionventas.data.local.VentaEntity
import com.example.gestionventas.data.remote.VentasApi
import com.example.gestionventas.data.remote.llamarApi
import com.example.gestionventas.data.remote.toEntity
import com.example.gestionventas.data.remote.toRequest
import kotlinx.coroutines.flow.Flow

class VentaRepository(
    private val api: VentasApi,
    private val dao: VentaDao,
    private val servicioDao: ServicioDao
) {

    fun servicios(): Flow<List<ServicioEntity>> = servicioDao.observarActivos()
    suspend fun obtenerServicio(tipo: String): ServicioEntity? = servicioDao.obtener(tipo)

    fun todasLasVentas(): Flow<List<VentaEntity>> = dao.observarTodas()
    fun ventasDeVendedor(vendedor: String): Flow<List<VentaEntity>> = dao.observarPorVendedor(vendedor)
    fun observarVenta(id: Long): Flow<VentaEntity?> = dao.observarPorId(id)
    fun observarHistorial(ventaId: Long): Flow<List<HistorialEntity>> = dao.observarHistorial(ventaId)

    suspend fun obtenerVenta(id: Long): VentaEntity? = dao.obtenerPorId(id)

    suspend fun existeCodigo(codigo: String, excluirId: Long): Boolean =
        dao.contarCodigo(codigo, excluirId) > 0

    suspend fun sincronizar() {
        llamarApi {
            val servicios = api.servicios().map { it.toEntity() }
            val ventas = api.ventas().map { it.toEntity() }
            val historial = api.historial().map { it.toEntity() }
            servicioDao.eliminarAusentes(servicios.map { it.tipo })
            servicioDao.upsertar(servicios)
            dao.eliminarAusentes(ventas.map { it.id })
            dao.upsertarVentas(ventas)
            dao.upsertarHistorial(historial)
        }
    }

    suspend fun crearVenta(venta: VentaEntity, usuario: String, accion: String, observacion: String = ""): Long {
        val creada = llamarApi { api.crear(venta.toRequest(usuario, accion, observacion)) }
        sincronizar()
        return creada.id
    }

    suspend fun actualizarVenta(nueva: VentaEntity, usuario: String, accion: String, observacion: String = "") {
        llamarApi { api.actualizar(nueva.id, nueva.toRequest(usuario, accion, observacion)) }
        sincronizar()
    }

    suspend fun eliminarVenta(venta: VentaEntity) {
        llamarApi { api.eliminar(venta.id) }
        sincronizar()
    }
}
