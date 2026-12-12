package com.example.usuarios.controller

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class ErroresController {

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun validacion(e: MethodArgumentNotValidException): ResponseEntity<Map<String, String>> {
        val mensaje = e.bindingResult.fieldErrors.firstOrNull()?.defaultMessage ?: "Datos inválidos"
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(mapOf("message" to mensaje))
    }
}
