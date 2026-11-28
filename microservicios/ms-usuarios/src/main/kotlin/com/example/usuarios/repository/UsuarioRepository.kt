package com.example.usuarios.repository

import com.example.usuarios.model.Usuario
import org.springframework.data.jpa.repository.JpaRepository

interface UsuarioRepository : JpaRepository<Usuario, String>
