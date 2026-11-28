package com.example.gestionventas.data.remote

import com.google.gson.Gson
import java.io.IOException
import retrofit2.HttpException

class ApiException(mensaje: String) : Exception(mensaje)

suspend fun <T> llamarApi(bloque: suspend () -> T): T =
    try {
        bloque()
    } catch (e: HttpException) {
        throw ApiException(mensajeDeError(e))
    } catch (e: IOException) {
        throw ApiException("No hay conexión con el servidor")
    }

fun mensajeDeError(e: HttpException): String {
    val cuerpo = try {
        e.response()?.errorBody()?.string()
    } catch (x: Exception) {
        null
    }
    val mensaje = try {
        Gson().fromJson(cuerpo, ErrorDto::class.java)?.message
    } catch (x: Exception) {
        null
    }
    return if (mensaje.isNullOrBlank()) "Error del servidor (${e.code()})" else mensaje
}
