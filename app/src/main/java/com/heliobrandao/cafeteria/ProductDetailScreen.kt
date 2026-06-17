package com.heliobrandao.cafeteria

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// 4. Tela de Detalhes do Produto: Exibe os dados completos do item escolhido e a ação de adicionar ao carrinho.

@Composable
fun ProductDetailScreen(productId: Int, onAddToCart: (Product) -> Unit) {
    val product = sampleMenu.find { it.id == productId }

    if (product != null) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Imagem maior do produto
            Text("☕", style = MaterialTheme.typography.displayLarge)
            Spacer(modifier = Modifier.height(16.dp))
            Text(product.name, style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(16.dp))
            // Descrição detalhada
            Text(product.description, style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(32.dp))
            Text("R$ ${"%.2f".format(product.price)}", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(32.dp))

            // Botão para adicionar o produto ao carrinho, com redirecionamento posterior [cite: 30, 31]
            Button(onClick = { onAddToCart(product) }) {
                Text("Adicionar ao Carrinho")
            }
        }
    }
}