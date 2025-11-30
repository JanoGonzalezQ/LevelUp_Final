package com.example.proyecto.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.proyecto.ui.screen.*
import com.example.proyecto.viewmodel.AuthViewModel
import com.example.proyecto.viewmodel.CarritoViewModel
import com.example.proyecto.viewmodel.FormularioViewModel

@Composable
fun AppNavigation(
    navController: NavHostController,
    formularioViewModel: FormularioViewModel,
    authViewModel: AuthViewModel,
    carritoViewModel: CarritoViewModel
) {
    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        composable("splash") {
            SplashScreen(
                onTimeout = {
                    navController.navigate("home") {
                        popUpTo("splash") { inclusive = true }
                    }
                }
            )
        }

        composable("home") {
            HomeScreen(
                onLoginClick = { navController.navigate("login") },
                onRegisterClick = { navController.navigate("register") },
                onCarritoClick = { navController.navigate("carrito") },
                onAddToCarrito = { producto ->
                    carritoViewModel.agregarAlCarrito(producto)
                }
            )
        }

        composable("login") {
            LoginScreen(
                authViewModel = authViewModel,
                onBackClick = { navController.popBackStack() },
                onSuccess = {
                    navController.navigate("perfil") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }

        composable("register") {
            RegistroScreen(viewModel = formularioViewModel)
        }

        composable("carrito") {
            CarritoScreen(
                items = carritoViewModel.items,
                total = carritoViewModel.total,
                onQuitar = { carritoViewModel.quitarDelCarrito(it) },
                onVolver = { navController.popBackStack() }
            )
        }

        composable("perfil") {
            ProfileScreen(
                usuario = authViewModel.usuarioActual.collectAsState().value,
                onEditar = { navController.navigate("editarPerfil") },
                onVolver = { navController.navigate("home") }
            )
        }

        composable("editarPerfil") {
            EditProfileScreen(
                authViewModel = authViewModel,
                onVolver = { navController.popBackStack() }
            )
        }
    }
}
