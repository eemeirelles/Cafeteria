package com.heliobrandao.cafeteria

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun CoffeeShopNavigation() {
    // 1. Criar o controlador de navegação
    val navController = rememberNavController()

    // Estado global do carrinho de compras (lembrado entre as transições de tela)
    val cartItems = remember { mutableStateListOf<CartItem>() }

    // 2. Definir o NavHost com a tela inicial
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        // Rota da Tela Inicial
        composable("home") {
            HomeScreen(
                onNavigateToMenu = { navController.navigate("menu") }
            )
        }

        // Rota da Tela de Cardápio
        composable("menu") {
            MenuScreen(
                onProductClick = { productId ->
                    // Navega passando o ID do produto como argumento na URL da rota
                    navController.navigate("detail/$productId")
                }
            )
        }

        // Rota da Tela de Detalhes (Configurada para receber um argumento dinâmico)
        composable(
            route = "detail/{productId}",
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStackEntry ->
            // Extrai o argumento passado
            val productId = backStackEntry.arguments?.getInt("productId") ?: 0

            ProductDetailScreen(
                productId = productId,
                onAddToCart = { selectedProduct ->
                    // Adiciona ou incrementa o produto no carrinho global
                    val existingItem = cartItems.find { it.product.id == selectedProduct.id }
                    if (existingItem != null) {
                        existingItem.quantity++
                    } else {
                        cartItems.add(CartItem(selectedProduct))
                    }
                    // Redireciona para o resumo do pedido
                    navController.navigate("summary")
                }
            )
        }

        // Rota da Tela de Resumo do Pedido
        composable("summary") {
            SummaryScreen(
                cart = cartItems,
                onConfirm = {
                    // Finaliza o pedido: limpa o carrinho e volta para a Home
                    cartItems.clear()
                    navController.navigate("home") {
                        // Limpa o histórico de navegação até a "home" para evitar que o usuário volte com o botão "Back"
                        popUpTo("home") { inclusive = true }
                    }
                }
            )
        }
    }
}
