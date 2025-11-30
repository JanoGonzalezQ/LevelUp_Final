package com.example.proyecto.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.proyecto.model.Carrito
import com.example.proyecto.ui.components.BotonSecundario
import com.example.proyecto.ui.components.CarritoItem
import kotlinx.coroutines.flow.StateFlow

@Composable
fun CarritoScreen(
    items: StateFlow<List<Carrito>>,
    total: StateFlow<Double>,
    onQuitar: (Carrito) -> Unit,
    onVolver: () -> Unit
) {
    val lista = items.collectAsState().value
    val totalCarrito = total.collectAsState().value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Mi Carrito", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(12.dp))

        if (lista.isEmpty()) {
            Text("Tu carrito está vacío.")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(lista) { item ->
                    CarritoItem(item, onRemove = { onQuitar(item) })
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text("Total: $${totalCarrito}")
        }

        Spacer(modifier = Modifier.height(20.dp))

        BotonSecundario("Volver", onClick = onVolver)
    }
}
