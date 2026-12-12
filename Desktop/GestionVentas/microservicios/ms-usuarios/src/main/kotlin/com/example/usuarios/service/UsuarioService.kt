package com.example.usuarios.service

import com.example.usuarios.dto.UsuarioResponse
import com.example.usuarios.model.Usuario
import com.example.usuarios.repository.UsuarioRepository
import java.security.MessageDigest
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

fun sha256(texto: String): String =
    MessageDigest.getInstance("SHA-256").digest(texto.toByteArray())
        .joinToString("") { "%02x".format(it) }

@Service
class UsuarioService(private val usuarios: UsuarioRepository) {

    fun login(username: String, password: String): UsuarioResponse {
        val cuenta = usuarios.findById(username.trim()).orElse(null)
        if (cuenta == null || !cuenta.activo || cuenta.hashClave != sha256(password)) {
            throw ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas")
        }
        return aRespuesta(cuenta)
    }

    fun listar(): List<UsuarioResponse> = usuarios.findAll().map { aRespuesta(it) }

    private fun aRespuesta(u: Usuario) = UsuarioResponse(u.username, u.nombre, u.perfil, u.sucursal)
}
