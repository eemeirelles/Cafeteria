package com.heliobrandao.cafeteria

// 2. Tela Inicial (Boas-vindas): Esta tela apresenta as boas-vindas, o espaço para o logotipo e o botão para iniciar o fluxo.

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(onNavigateToMenu: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Espaço destinado à imagem de boas-vindas e logotipo da cafeteria
        Text(text = "☕ LOGOTIPO", style = MaterialTheme.typography.displayLarge)
        Spacer(modifier = Modifier.height(32.dp))
        Text(text = "Bem-vindo à nossa Cafeteria!", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(32.dp))

        // Botão que leva o usuário à tela de cardápio [cite: 25]
        Button(onClick = onNavigateToMenu) {
            Text("Ver Cardápio")
        }
    }
}