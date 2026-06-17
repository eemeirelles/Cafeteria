package com.heliobrandao.cafeteria

// 3. Tela de Cardápio: Apresenta a lista de produtos. Cada item é clicável e direciona para os detalhes.

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

@Composable
fun MenuScreen(onProductClick: (Int) -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Nosso Cardápio", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        // Lista para apresentar os produtos disponíveis [cite: 27]
        LazyColumn {
            items(sampleMenu) { product ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        // Implementação do clique em cada item [cite: 28]
                        .clickable { onProductClick(product.id) }
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Espaço reservado para a imagem do produto [cite: 27]
                        Text("☕", style = MaterialTheme.typography.headlineMedium)
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            // Nome do produto e preço [cite: 27]
                            Text(product.name, style = MaterialTheme.typography.titleMedium)
                            Text("R$ ${"%.2f".format(product.price)}")
                        }
                    }
                }
            }
        }
    }
}