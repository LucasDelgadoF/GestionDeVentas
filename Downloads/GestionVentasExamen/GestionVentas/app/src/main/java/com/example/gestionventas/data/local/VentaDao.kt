package com.example.gestionventas.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface VentaDao {

    @Upsert
    suspend fun upsertarVentas(ventas: List<VentaEntity>)

    @Upsert
    suspend fun upsertarHistorial(historial: List<HistorialEntity>)

    @Query("DELETE FROM ventas WHERE id NOT IN (:ids)")
    suspend fun eliminarAusentes(ids: List<Long>)

    @Query("SELECT * FROM ventas WHERE id = :id")
    suspend fun obtenerPorId(id: Long): VentaEntity?

    @Query("SELECT * FROM ventas WHERE id = :id")
    fun observarPorId(id: Long): Flow<VentaEntity?>

    @Query("SELECT * FROM ventas ORDER BY fechaActualizacion DESC")
    fun observarTodas(): Flow<List<VentaEntity>>

    @Query("SELECT * FROM ventas WHERE vendedor = :vendedor ORDER BY fechaActualizacion DESC")
    fun observarPorVendedor(vendedor: String): Flow<List<VentaEntity>>

    @Query("SELECT COUNT(*) FROM ventas WHERE codigoAutorizacion = :codigo AND id != :excluirId")
    suspend fun contarCodigo(codigo: String, excluirId: Long): Int

    @Query("SELECT * FROM historial WHERE ventaId = :ventaId ORDER BY fechaHora DESC, id DESC")
    fun observarHistorial(ventaId: Long): Flow<List<HistorialEntity>>
}
