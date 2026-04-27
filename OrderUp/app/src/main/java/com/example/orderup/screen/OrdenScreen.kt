package com.example.orderup.screen
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.orderup.components.OrdenItemCard
import com.example.orderup.model.Producto


class OrdenScreen(
    onEliminarProducto: Function<Unit>,
    orden: Map<Producto, Int>,
    onConfirmarOrden: () -> Unit,
    onRegresarMenu: () -> Unit
) {

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun OrdenScreen(
        orden: Map<Producto, Int>,
        onEliminarProducto: (Producto) -> Unit,
        onConfirmarOrden: () -> Unit,
        onRegresarMenu: () -> Unit
    ) {
        val context = LocalContext.current
        val total = orden.entries.sumOf { it.key.precio * it.value }

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Mi orden") },
                    navigationIcon = {
                        Button(onClick = onRegresarMenu) {
                            Text("Menú")
                        }
                    }
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(8.dp)
            ) {
                if (orden.isEmpty()) {
                    Text("No hay productos en la orden.")
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f)
                    ) {
                        items(orden.entries.toList()) { item ->
                            OrdenItemCard(
                                producto = item.key,
                                cantidad = item.value,
                                onEliminar = {
                                    onEliminarProducto(item.key)
                                }
                            )
                        }
                    }

                    Text(
                        text = "Total: $${String.format("%.2f", total)}",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = {
                            onConfirmarOrden()
                            Toast.makeText(
                                context,
                                "Orden confirmada con éxito",
                                Toast.LENGTH_SHORT
                            ).show()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Confirmar orden")
                    }
                }
            }
        }
    }
}