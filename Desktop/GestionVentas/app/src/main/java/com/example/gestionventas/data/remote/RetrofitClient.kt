package com.example.gestionventas.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private fun <T> crear(baseUrl: String, servicio: Class<T>): T =
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(servicio)

    val usuariosApi: UsuariosApi by lazy { crear(ApiConfig.URL_USUARIOS, UsuariosApi::class.java) }
    val ventasApi: VentasApi by lazy { crear(ApiConfig.URL_VENTAS, VentasApi::class.java) }
    val indicadoresApi: IndicadoresApi by lazy { crear(ApiConfig.URL_INDICADORES, IndicadoresApi::class.java) }
}
