package com.heliobrandao.cafeteria

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // O setContent é o ponto de entrada da nossa interface Jetpack Compose
        setContent {
            // Aplica o tema padrão do Material Design do seu projeto
            MaterialTheme {
                // A Surface é o container base que define a cor de fundo do app
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Chamamos a nossa função de navegação que gerencia todas as telas
                    CoffeeShopNavigation()
                }
            }
        }
    }
}
