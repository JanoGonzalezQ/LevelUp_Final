package com.example.proyecto.ui.screen

import android.graphics.Color.blue
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.proyecto.model.Producto
import com.example.proyecto.ui.components.BarraSuperior
import com.example.proyecto.ui.components.ProductoCard
import com.example.proyecto.ui.components.TituloSeccion

@Composable
fun HomeScreen(
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit,
    onCarritoClick: () -> Unit,
    onAddToCarrito: (Producto) -> Unit
) {
    val productosDemo = listOf(
        Producto(
            nombreProducto = "Teclado Mecánico RGB",
            descripcion = "Teclado con switches blue y retroiluminación RGB personalizable.",
            precio = 45990.0,
            stock = 8,
            categoria = "Accesorios"
        ),
        Producto(
            nombreProducto = "Silla Gamer ErgoX",
            descripcion = "Silla ergonómica con soporte lumbar y reclinación 165°.",
            precio = 129990.0,
            stock = 3,
            categoria = "Mobiliario"
        ),
        Producto(
            nombreProducto = "Webcam Full HD 1080p",
            descripcion = "Cámara con micrófono integrado y autoenfoque.",
            precio = 34990.0,
            stock = 15,
            categoria = "Streaming"
        ),

        Producto(
            nombreProducto = "Play Station 5",
            descripcion = "Consola PS5 Slim.",
            precio = 349900.0,
            stock = 12,
            categoria = "Consolas"
    )

    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .background(Color(0xFF03036B))
    ) {


        BarraSuperior(
            onLogin = onLoginClick,
            onRegister = onRegisterClick,
            onCarrito = onCarritoClick
        )

        Spacer(modifier = Modifier.height(16.dp))

        TituloSeccion("Productos destacados"
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(productosDemo) { producto ->
                ProductoCard(
                    producto = producto,
                    onAdd = { onAddToCarrito(producto) }
                )
            }
        }
    }
}
