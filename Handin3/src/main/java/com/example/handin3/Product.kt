package com.example.handin3

class Product (
    val productName: String,
    val quantity: Int
){
    override fun toString(): String {
        return "Product name: $productName, quantity: $quantity"
    }
}