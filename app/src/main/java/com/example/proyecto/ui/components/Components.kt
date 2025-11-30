package com.example.proyecto.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.proyecto.R
import com.example.proyecto.model.Carrito
import com.example.proyecto.model.Producto
import com.example.proyecto.ui.theme.NeonBlue
import com.example.proyecto.ui.theme.Pink80


// 1. LOGO APP

@Composable
fun LogoApp(size: Int = 64) {
    Image(
        painter = painterResource(id = R.drawable.logo_levelup),
        contentDescription = "Logo Level Up",
        modifier = Modifier.size(size.dp)
    )
}

// 2. TÍTULO DE SECCIÓN

@Composable
fun TituloSeccion(
    text: String,

) {
    Text(
        text = text,
        color = Color.White,
        style = MaterialTheme.typography.titleMedium.copy(
            fontWeight = FontWeight.Bold
        ),
        modifier = Modifier.padding(vertical = 8.dp)
    )
}


// 3. BOTÓN PRIMARIO (reutilizable)

@Composable
fun BotonPrimario(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp)
    ) {
        Text(text)
    }
}


// 4. BOTÓN SECUNDARIO (opcional para “Volver”)

@Composable
fun BotonSecundario(text: String, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp)
    ) {
        Text(text)
    }
}


// 5. CAMPO DE TEXTO DE USUARIO (para Login/Registro/Perfil)

@Composable
fun UserTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(label) },
        singleLine = true
    )
}


// 6. CARD DE PRODUCTO

@Composable
fun ProductoCard(
    producto: Producto,
    onAdd: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(producto.nombreProducto, style = MaterialTheme.typography.titleLarge)
            Text(producto.descripcion)
            Text("Categoría: ${producto.categoria}")
            Text("Precio: $${producto.precio}")
            Text("Stock: ${producto.stock}")

            Spacer(modifier = Modifier.height(8.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Button(onClick = onAdd) {
                    Text("Agregar al carrito")
                }
            }
        }
    }
}


// 7. ITEM DE CARRITO

@Composable
fun CarritoItem(
    item: Carrito,
    onRemove: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(item.producto.nombreProducto, style = MaterialTheme.typography.titleMedium)
            Text("Cantidad: ${item.cantidad}")
            Text("Subtotal: $${item.cantidad * item.producto.precio}")

            Spacer(modifier = Modifier.height(8.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                OutlinedButton(onClick = onRemove) {
                    Text("Quitar")
                }
            }
        }
    }
}


// 8. BARRA SUPERIOR REUTILIZABLE

@Composable
fun BarraSuperior(
    onLogin: () -> Unit,
    onRegister: () -> Unit,
    onCarrito: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Row(verticalAlignment = Alignment.CenterVertically) {
            LogoApp(size = 48)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Level Up Gamer",
                style = MaterialTheme.typography.titleLarge,
                color = Color(0xFF00E5FF)
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp),
            horizontalAlignment = Alignment.End
        ) {
            Button(onClick = onLogin) { Text("Iniciar sesión") }
            Button(onClick = onRegister) { Text("Registrarse") }
            Button(onClick = onCarrito) { Text("Mi carrito") }
        }
    }
}
