package com.example.gestionventas.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestionventas.data.remote.ApiException
import com.example.gestionventas.data.remote.RetrofitClient
import com.example.gestionventas.data.repository.AuthRepository
import com.example.gestionventas.model.Credential
import com.example.gestionventas.model.LoginUiState
import com.example.gestionventas.model.Usuario
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = AuthRepository(RetrofitClient.usuariosApi)

    private val _estado = MutableStateFlow(LoginUiState())
    val estado: StateFlow<LoginUiState> = _estado

    fun onUsernameChange(valor: String) {
        _estado.update { it.copy(username = valor, usernameError = null, error = null) }
    }

    fun onPasswordChange(valor: String) {
        _estado.update { it.copy(password = valor, passwordError = null, error = null) }
    }

    fun submit(onSuccess: (Usuario) -> Unit) {
        val a = _estado.value
        val uErr = if (a.username.isBlank()) "Ingrese su usuario" else null
        val pErr = if (a.password.isBlank()) "Ingrese su contraseña" else null
        if (uErr != null || pErr != null) {
            _estado.update { it.copy(usernameError = uErr, passwordError = pErr) }
            return
        }
        _estado.update { it.copy(isLoading = true, error = null) }
        viewModelScope.launch {
            try {
                val usuario = repo.login(Credential(a.username.trim(), a.password))
                if (usuario == null) {
                    _estado.update { it.copy(isLoading = false, error = "Credenciales inválidas") }
                } else {
                    _estado.update { LoginUiState() }
                    onSuccess(usuario)
                }
            } catch (e: ApiException) {
                _estado.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }
}
