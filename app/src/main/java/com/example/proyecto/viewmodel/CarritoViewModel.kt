package com.example.proyecto.viewmodel

import androidx.lifecycle.ViewModel
import com.example.proyecto.model.Carrito
import com.example.proyecto.model.Producto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class CarritoViewModel : ViewModel() {

    private val _items = MutableStateFlow<List<Carrito>>(emptyList())
    val items: StateFlow<List<Carrito>> = _items

    private val _total = MutableStateFlow(0.0)
    val total: StateFlow<Double> = _total

    fun agregarAlCarrito(producto: Producto) {
        val listaActual = _items.value.toMutableList()

        // 🔑 buscar si YA existe ese producto en el carrito
        val index = listaActual.indexOfFirst { it.producto.nombreProducto == producto.nombreProducto }
        if (index >= 0) {
            // mismo producto → aumentar cantidad
            val existente = listaActual[index]
            listaActual[index] = existente.copy(
                cantidad = existente.cantidad + 1
            )
        } else {
            // producto distinto → crear nueva línea en el carrito
            listaActual.add(
                Carrito(
                    producto = producto,
                    cantidad = 1
                )
            )
        }

        _items.value = listaActual
        recalcularTotal()
    }

    fun quitarDelCarrito(item: Carrito) {
        val listaActual = _items.value.toMutableList()

        val index = listaActual.indexOfFirst { it.producto.nombreProducto == item.producto.nombreProducto }
        if (index >= 0) {
            val existente = listaActual[index]
            if (existente.cantidad > 1) {
                // Si hay más de 1, solo restamos cantidad
                listaActual[index] = existente.copy(
                    cantidad = existente.cantidad - 1
                )
            } else {
                // Si había solo 1, eliminamos la línea del carrito
                listaActual.removeAt(index)
            }
        }

        _items.value = listaActual
        recalcularTotal()
    }

    private fun recalcularTotal() {
        _total.value = _items.value.sumOf { it.cantidad * it.producto.precio }
    }
}
