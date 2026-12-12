package com.example.gestionventas.data.repository

import com.example.gestionventas.data.remote.IndicadoresApi
import com.example.gestionventas.data.remote.llamarApi

data class Indicadores(
    val uf: Double?,
    val dolar: Double?
)

class IndicadoresRepository(private val api: IndicadoresApi) {

    suspend fun obtener(): Indicadores {
        val respuesta = llamarApi { api.indicadores() }
        return Indicadores(uf = respuesta.uf?.valor, dolar = respuesta.dolar?.valor)
    }
}
