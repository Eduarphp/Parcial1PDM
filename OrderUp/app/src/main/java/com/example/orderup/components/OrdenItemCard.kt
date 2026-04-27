package com.example.orderup.components
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.orderup.model.Producto

class OrdenItemCard(producto: Producto, onEliminar: () -> Unit, cantidad: Int) {

    @Composable
    fun OrdenItemCard(
        producto: Producto,
        cantidad: Int,
        onEliminar: () -> Unit
    ) {
        val subtotal = producto.precio * cantidad

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Column(
                modifier = Modifier.padding(12.dp)
            ) {
                Text(
                    text = producto.nombre,
                    style = MaterialTheme.typography.titleMedium
                )

                Text("Cantidad: $cantidad")
                Text("Precio unitario: $${producto.precio}")
                Text("Subtotal: $${String.format("%.2f", subtotal)}")

                Spacer(modifier = Modifier.height(8.dp))

                Button(onClick = onEliminar) {
                    Text("Eliminar")
                }
            }
        }
    }
}