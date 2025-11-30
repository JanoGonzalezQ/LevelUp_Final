package com.example.proyecto.ui.screen

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import com.example.proyecto.ui.components.BotonPrimario
import com.example.proyecto.ui.components.BotonSecundario
import com.example.proyecto.ui.components.UserTextField
import com.example.proyecto.viewmodel.AuthViewModel
import com.example.proyecto.viewmodel.LoginStatus

@Composable
fun LoginScreen(
    authViewModel: AuthViewModel,
    onBackClick: () -> Unit,
    onSuccess: () -> Unit
) {
    var correo by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }

    val loginStatus by authViewModel.loginStatus.collectAsState()

    val borderColor by animateColorAsState(
        targetValue = when (loginStatus) {
            LoginStatus.Error -> Color.Red
            LoginStatus.Success -> Color(0xFF4CAF50)
            LoginStatus.Idle -> MaterialTheme.colorScheme.outline
        },
        label = "login_border"
    )

    if (loginStatus == LoginStatus.Success) {
        LaunchedEffect(Unit) {
            onSuccess()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(3.dp, borderColor, RoundedCornerShape(16.dp))
                .padding(20.dp)
        ) {

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {

                Text("Iniciar sesión", style = MaterialTheme.typography.titleLarge)

                UserTextField(
                    label = "Correo",
                    value = correo,
                    onValueChange = {
                        correo = it
                        authViewModel.resetStatus()
                    }
                )

                UserTextField(
                    label = "Contraseña",
                    value = contrasena,
                    onValueChange = {
                        contrasena = it
                        authViewModel.resetStatus()
                    }
                )

                BotonPrimario(
                    text = "Ingresar",
                    onClick = { authViewModel.login(correo, contrasena) }
                )

                BotonSecundario(
                    text = "Volver",
                    onClick = onBackClick
                )

                when (loginStatus) {
                    LoginStatus.Error -> Text("Credenciales incorrectas", color = Color.Red)
                    LoginStatus.Success -> Text("Bienvenido!", color = Color(0xFF4CAF50))
                    LoginStatus.Idle -> {}
                }
            }
        }
    }
}
