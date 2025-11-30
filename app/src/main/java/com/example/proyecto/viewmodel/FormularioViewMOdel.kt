package com.example.proyecto.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyecto.data.UsuarioDao
import com.example.proyecto.model.Usuario
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FormularioViewModel(private val usuarioDao: UsuarioDao) : ViewModel() {

    private val _usuarios = MutableStateFlow<List<Usuario>>(emptyList())
    val usuarios: StateFlow<List<Usuario>> = _usuarios

    fun agregarUsuario(nombre: String, correo: String, contrasena: String) {
        val nuevoUsuario = Usuario(
            nombre = nombre,
            correo = correo,
            contrasena = contrasena
        )

        viewModelScope.launch {
            usuarioDao.insertar(nuevoUsuario)
            _usuarios.value = usuarioDao.obtenerUsuarios()
        }
    }

    fun cargarUsuarios() {
        viewModelScope.launch {
            _usuarios.value = usuarioDao.obtenerUsuarios()
        }
    }
}
