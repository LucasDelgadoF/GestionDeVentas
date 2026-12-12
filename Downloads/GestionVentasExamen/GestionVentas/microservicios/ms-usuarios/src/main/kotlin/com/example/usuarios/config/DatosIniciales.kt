package com.example.usuarios.config

import com.example.usuarios.model.Usuario
import com.example.usuarios.repository.UsuarioRepository
import com.example.usuarios.service.sha256
import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component

@Component
class DatosIniciales(private val usuarios: UsuarioRepository) : CommandLineRunner {

    override fun run(vararg args: String) {
        if (usuarios.count() == 0L) {
            usuarios.saveAll(
                listOf(
                    Usuario("vendedor1", "Vendedor Uno (ficticio)", "VENDEDOR", "Sucursal Puente Alto", sha256("vend123")),
                    Usuario("vendedor2", "Vendedor Dos (ficticio)", "VENDEDOR", "Sucursal Santiago", sha256("vend123")),
                    Usuario("encargado", "Encargado de Gestión (ficticio)", "ENCARGADO", "Casa Matriz", sha256("enc123"))
                )
            )
        }
    }
}
