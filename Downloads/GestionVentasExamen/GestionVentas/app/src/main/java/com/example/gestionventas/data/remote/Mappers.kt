package com.example.gestionventas.data.remote

import com.example.gestionventas.data.local.HistorialEntity
import com.example.gestionventas.data.local.ServicioEntity
import com.example.gestionventas.data.local.VentaEntity
import com.example.gestionventas.model.Perfil
import com.example.gestionventas.model.Usuario

fun VentaDto.toEntity() = VentaEntity(
    id = id,
    tipoServicio = tipoServicio,
    prestador = prestador,
    fechaOperacion = fechaOperacion,
    cliente = cliente,
    monto = monto,
    codigoAutorizacion = codigoAutorizacion,
    respaldoUri = respaldoUri,
    estado = estado,
    observaciones = observaciones,
    vendedor = vendedor,
    observacionRevision = observacionRevision,
    revisadoPor = revisadoPor,
    fechaActualizacion = fechaActualizacion
)

fun VentaEntity.toRequest(usuario: String, accion: String, observacion: String = "") = VentaRequest(
    tipoServicio = tipoServicio,
    prestador = prestador,
    fechaOperacion = fechaOperacion,
    cliente = cliente,
    monto = monto,
    codigoAutorizacion = codigoAutorizacion,
    respaldoUri = respaldoUri,
    estado = estado,
    observaciones = observaciones,
    vendedor = vendedor,
    observacionRevision = observacionRevision,
    revisadoPor = revisadoPor,
    usuario = usuario,
    accion = accion,
    observacion = observacion
)

fun HistorialDto.toEntity() = HistorialEntity(
    id = id,
    ventaId = ventaId,
    estadoAnterior = estadoAnterior,
    estadoNuevo = estadoNuevo,
    accion = accion,
    usuario = usuario,
    fechaHora = fechaHora,
    observacion = observacion
)

fun ServicioDto.toEntity() = ServicioEntity(
    tipo = tipo,
    prestador = prestador,
    porcentajeComision = porcentajeComision,
    activo = activo
)

fun UsuarioDto.toModel() = Usuario(
    username = username,
    nombre = nombre,
    perfil = Perfil.valueOf(perfil),
    sucursal = sucursal
)
