package com.example.proyecto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.example.proyecto.data.UsuarioDatabase
import com.example.proyecto.ui.navigation.AppNavigation
import com.example.proyecto.ui.theme.ProyectoTheme
import com.example.proyecto.viewmodel.AuthViewModel
import com.example.proyecto.viewmodel.CarritoViewModel
import com.example.proyecto.viewmodel.FormularioViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            val context = LocalContext.current

            // Base de datos Room
            val database = remember {
                Room.databaseBuilder(
                    context,
                    UsuarioDatabase::class.java,
                    "usuario.db"
                ).build()
            }

            // ViewModel para registro
            val formularioViewModel = remember {
                FormularioViewModel(database.usuarioDao())
            }

            // ViewModel de autenticación
            val authViewModel = remember {
                AuthViewModel(database.usuarioDao())
            }

            // ViewModel del carrito
            val carritoViewModel = remember {
                CarritoViewModel()
            }

            val navController = rememberNavController()

            ProyectoTheme {
                AppNavigation(
                    navController = navController,
                    formularioViewModel = formularioViewModel,
                    authViewModel = authViewModel,
                    carritoViewModel = carritoViewModel
                )
            }
        }
    }
}
