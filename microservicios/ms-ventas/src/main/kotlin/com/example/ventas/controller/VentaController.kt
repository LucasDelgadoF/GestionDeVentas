package com.example.ventas.controller

import com.example.ventas.dto.VentaRequest
import com.example.ventas.model.Historial
import com.example.ventas.model.Servicio
import com.example.ventas.model.Venta
import com.example.ventas.service.VentaService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api")
class VentaController(private val service: VentaService) {

    @GetMapping("/servicios")
    fun servicios(): List<Servicio> = service.servicios()

    @GetMapping("/ventas")
    fun listar(): List<Venta> = service.listar()

    @GetMapping("/ventas/{id}")
    fun obtener(@PathVariable("id") id: Long): Venta = service.obtener(id)

    @GetMapping("/ventas/{id}/historial")
    fun historialDe(@PathVariable("id") id: Long): List<Historial> = service.historialDe(id)

    @GetMapping("/historial")
    fun historial(): List<Historial> = service.historialCompleto()

    @PostMapping("/ventas")
    @ResponseStatus(HttpStatus.CREATED)
    fun crear(@Valid @RequestBody request: VentaRequest): Venta = service.crear(request)

    @PutMapping("/ventas/{id}")
    fun actualizar(@PathVariable("id") id: Long, @Valid @RequestBody request: VentaRequest): Venta =
        service.actualizar(id, request)

    @DeleteMapping("/ventas/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun eliminar(@PathVariable("id") id: Long) = service.eliminar(id)
}
