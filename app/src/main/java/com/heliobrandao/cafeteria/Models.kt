package com.heliobrandao.cafeteria

// 1. Modelos de Dados: Primeiro, criamos as classes para representar os produtos e os itens do carrinho.

// Representa as informações sobre cada item do cardápio [cite: 15]
data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val description: String
)

// Representa os itens selecionados e a quantidade [cite: 33]
data class CartItem(
    val product: Product,
    var quantity: Int = 1
)

// Lista de produtos disponíveis para pedidos [cite: 14]
val sampleMenu = listOf(
    Product(1, "Café Expresso", 5.50, "Café puro e forte, feito na hora com grãos selecionados."),
    Product(2, "Cappuccino", 8.90, "Expresso com leite vaporizado e uma generosa camada de espuma."),
    Product(3, "Mocha", 12.00, "Deliciosa mistura de café expresso, leite quente e chocolate.")
)