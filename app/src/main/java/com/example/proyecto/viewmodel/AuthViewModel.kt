package com.example.proyecto.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyecto.data.UsuarioDao
import com.example.proyecto.model.Usuario
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(private val usuarioDao: UsuarioDao) : ViewModel() {

    private val _loginStatus = MutableStateFlow(LoginStatus.Idle)
    val loginStatus: StateFlow<LoginStatus> = _loginStatus

    private val _usuarioActual = MutableStateFlow<Usuario?>(null)
    val usuarioActual: StateFlow<Usuario?> = _usuarioActual

    fun login(correo: String, contrasena: String) {
        viewModelScope.launch {
            val usuario = usuarioDao.login(correo, contrasena)
            if (usuario != null) {
                _usuarioActual.value = usuario
                _loginStatus.value = LoginStatus.Success
            } else {
                _loginStatus.value = LoginStatus.Error
            }
        }
    }

    fun resetStatus() {
        _loginStatus.value = LoginStatus.Idle
    }

    fun actualizarPerfil(nombre: String, correo: String) {
        viewModelScope.launch {
            val usuario = _usuarioActual.value ?: return@launch

            val actualizado = usuario.copy(
                nombre = nombre,
                correo = correo
            )

            usuarioDao.actualizarUsuario(actualizado)
            _usuarioActual.value = actualizado
        }
    }
}
