package com.example.proyecto.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.proyecto.model.Usuario
import com.example.proyecto.ui.components.BotonPrimario
import com.example.proyecto.ui.components.BotonSecundario
import com.example.proyecto.ui.components.TituloSeccion

@Composable
fun ProfileScreen(
    usuario: Usuario?,
    onEditar: () -> Unit,
    onVolver: () -> Unit
) {
    if (usuario == null) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("No se encontró usuario.")
            BotonSecundario("Volver", onClick = onVolver)
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        TituloSeccion("Perfil de Usuario")

        Text("Nombre: ${usuario.nombre}")
        Text("Correo: ${usuario.correo}")

        Spacer(modifier = Modifier.height(20.dp))

        BotonPrimario("Editar perfil", onClick = onEditar)
        BotonSecundario("Volver", onClick = onVolver)
    }
}
