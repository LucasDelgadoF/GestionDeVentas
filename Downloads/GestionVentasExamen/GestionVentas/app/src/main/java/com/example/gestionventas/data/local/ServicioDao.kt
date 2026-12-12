package com.example.gestionventas.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface ServicioDao {
    @Upsert
    suspend fun upsertar(servicios: List<ServicioEntity>)

    @Query("DELETE FROM servicios WHERE tipo NOT IN (:tipos)")
    suspend fun eliminarAusentes(tipos: List<String>)

    @Query("SELECT * FROM servicios WHERE activo = 1 ORDER BY tipo")
    fun observarActivos(): Flow<List<ServicioEntity>>

    @Query("SELECT * FROM servicios WHERE tipo = :tipo LIMIT 1")
    suspend fun obtener(tipo: String): ServicioEntity?
}
