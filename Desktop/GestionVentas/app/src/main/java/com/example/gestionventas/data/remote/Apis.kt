package com.example.gestionventas.data.remote

import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface UsuariosApi {
    @POST("api/usuarios/login")
    suspend fun login(@Body request: LoginRequest): UsuarioDto
}

interface VentasApi {
    @GET("api/servicios")
    suspend fun servicios(): List<ServicioDto>

    @GET("api/ventas")
    suspend fun ventas(): List<VentaDto>

    @GET("api/historial")
    suspend fun historial(): List<HistorialDto>

    @POST("api/ventas")
    suspend fun crear(@Body request: VentaRequest): VentaDto

    @PUT("api/ventas/{id}")
    suspend fun actualizar(@Path("id") id: Long, @Body request: VentaRequest): VentaDto

    @DELETE("api/ventas/{id}")
    suspend fun eliminar(@Path("id") id: Long)
}

interface IndicadoresApi {
    @GET("api")
    suspend fun indicadores(): IndicadoresDto
}
