package com.example.orderup.screen
import com.example.orderup.components.ProductToCard
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.orderup.model.Producto
class MenuScreen(
    onAgregarProducto: Function<Unit>,
    onIrOrden: () -> Unit,
    orden: Map<Producto, Int>
) {

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun MenuScreen(
        orden: Map<Producto, Int>,
        onAgregarProducto: (Producto) -> Unit,
        onIrOrden: () -> Unit
    ) {
        val totalItems = orden.values.sum()

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Menú OrderUp") },
                    actions = {
                        Button(onClick = onIrOrden) {
                            Text("Mi orden ($totalItems)")
                        }
                    }
                )
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier.padding(padding)
            ) {
                items(menu) { producto ->
                    ProducToCard(
                        producto = producto,
                        cantidad = orden[producto] ?: 0,
                        onClick = {
                            onAgregarProducto(producto)
                        }
                    )
                }
            }
        }
    }

    @Composable
    fun ProducToCard(producto: Int, cantidad: Int, onClick: () -> Unit) {
        TODO("Not yet implemented")
    }
}

