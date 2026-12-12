package com.example.gestionventas.data.repository

import com.example.gestionventas.data.remote.ApiException
import com.example.gestionventas.data.remote.LoginRequest
import com.example.gestionventas.data.remote.UsuariosApi
import com.example.gestionventas.data.remote.toModel
import com.example.gestionventas.model.Credential
import com.example.gestionventas.model.Usuario
import java.io.IOException
import retrofit2.HttpException

class AuthRepository(private val api: UsuariosApi) {

    suspend fun login(credential: Credential): Usuario? =
        try {
            api.login(LoginRequest(credential.username, credential.password)).toModel()
        } catch (e: HttpException) {
            if (e.code() == 401) null else throw ApiException("Error del servidor (${e.code()})")
        } catch (e: IOException) {
            throw ApiException("No hay conexión con el servidor")
        }
}
