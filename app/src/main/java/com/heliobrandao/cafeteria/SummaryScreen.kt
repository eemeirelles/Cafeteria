package com.heliobrandao.cafeteria

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// 5. Tela de Resumo do Pedido: Mostra a revisão da compra antes da conclusão.

@Composable
fun SummaryScreen(cart: List<CartItem>, onConfirm: () -> Unit) {
    val total = cart.sumOf { it.product.price * it.quantity }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Resumo do Pedido", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        // Lista dos itens selecionados, com quantidade [cite: 33]
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(cart) { item ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("${item.quantity}x ${item.product.name}")
                    Text("R$ ${"%.2f".format(item.product.price * item.quantity)}")
                }
            }
        }

        Divider()
        Spacer(modifier = Modifier.height(16.dp))
        // Valor total [cite: 33]
        Text("Total: R$ ${"%.2f".format(total)}", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        // Botão que finaliza a interação [cite: 34]
        Button(
            onClick = onConfirm,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Confirmar Pedido")
        }
    }
}