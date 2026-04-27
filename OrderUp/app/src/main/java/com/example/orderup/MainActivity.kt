package com.example.orderup
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.orderup.model.Producto
import com.example.orderup.screen.MenuScreen
import com.example.orderup.screen.OrdenScreen
import com.example.orderup.ui.theme.OrderUpTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OrderUpTheme {
                OrderUpApp()
            }
        }
    }
}

@Composable
fun OrderUpApp() {
    var pantallaActual by remember { mutableStateOf("menu") }
    var orden by remember { mutableStateOf<Map<Producto, Int>>(emptyMap()) }

    fun agregarProducto(producto: Producto) {
        val cantidadActual = orden[producto] ?: 0
        orden = orden + (producto to cantidadActual + 1)
    }

    fun eliminarProducto(producto: Producto) {
        orden = orden - producto
    }

    fun confirmarOrden() {
        orden = emptyMap()
        pantallaActual = "menu"
    }

    if (pantallaActual == "menu") {
        MenuScreen(
            orden = orden,
            onAgregarProducto = { producto: Producto ->
                agregarProducto(producto)
            },
            onIrOrden = {
                pantallaActual = "orden"
            }
        )
    } else {
        OrdenScreen(
            orden = orden,
            onEliminarProducto = { producto: Producto ->
                eliminarProducto(producto)
            },
            onConfirmarOrden = {
                confirmarOrden()
            },
            onRegresarMenu = {
                pantallaActual = "menu"
            }
        )
    }
}