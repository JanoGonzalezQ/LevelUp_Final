package com.example.proyecto.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.proyecto.ui.components.BotonPrimario
import com.example.proyecto.ui.components.BotonSecundario
import com.example.proyecto.ui.components.UserTextField
import com.example.proyecto.viewmodel.AuthViewModel

@Composable
fun EditProfileScreen(
    authViewModel: AuthViewModel,
    onVolver: () -> Unit
) {
    val usuario = authViewModel.usuarioActual.collectAsState().value

    if (usuario == null) {
        Text("No se encontró usuario.")
        return
    }

    var nombre by remember { mutableStateOf(usuario.nombre) }
    var correo by remember { mutableStateOf(usuario.correo) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text("Editar Perfil", style = MaterialTheme.typography.titleLarge)

        UserTextField("Nombre", nombre) { nombre = it }
        UserTextField("Correo", correo) { correo = it }

        Spacer(modifier = Modifier.height(16.dp))

        BotonPrimario("Guardar cambios") {
            authViewModel.actualizarPerfil(nombre, correo)
            onVolver()
        }

        BotonSecundario("Cancelar", onClick = onVolver)
    }
}
