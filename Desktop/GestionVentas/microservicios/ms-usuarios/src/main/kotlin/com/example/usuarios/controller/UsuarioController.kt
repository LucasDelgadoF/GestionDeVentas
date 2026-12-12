package com.example.usuarios.controller

import com.example.usuarios.dto.LoginRequest
import com.example.usuarios.dto.UsuarioResponse
import com.example.usuarios.service.UsuarioService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/usuarios")
class UsuarioController(private val service: UsuarioService) {

    @PostMapping("/login")
    fun login(@Valid @RequestBody request: LoginRequest): UsuarioResponse =
        service.login(request.username, request.password)

    @GetMapping
    fun listar(): List<UsuarioResponse> = service.listar()
}
