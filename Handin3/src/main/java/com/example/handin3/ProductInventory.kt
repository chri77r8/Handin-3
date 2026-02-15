package com.example.handin3

class ProductInventory {
    val products = mutableListOf<Product>()

    fun showInventory() {
        for (product in products)
            println(product)
    }

    fun removeProduct(product: Product) {
        products.remove(product)
    }

    fun addProduct(product: Product) {
        products.add(product)
    }
}