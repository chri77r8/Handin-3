package com.example.handin3

fun main() {

    val opgave1 = article()

    val opgave2 = redditPost()

    val words = listOf("apple", "banana", "apple", "orange", "banana", "apple", "orange", "banana", "apple","banana", "apple", "orange", "banana","banana", "apple", "orange", "apple", "orange", "banana")
    val opgave3 = wordsList(words)

    val opgave4 = products()
}

fun article() {

    val articleList = listOf(Article("Mark", "Iron Lung"),
        Article("Bobby", "Your mom"),
        Article("Toby", "Life of Pi"),
        Article("Emma", "The Incredibles"),
        Article("Tony", "Chopper"))

    for (article in articleList) {
        println(article.toString())
    }

}

fun redditPost() {
    val firstRedditPost = RedditPost("Chris", "Tyson").displayDetails()
    val secondRedditPost = RedditPost("Tony", "Chopper").displayDetails()

    println(firstRedditPost)
    println(secondRedditPost)
}

fun wordsList(listOfWords: List<String>) {
    val wordFrequency = mutableMapOf<String, Int>()
    for (word in listOfWords) {
        val countWords = wordFrequency.getOrDefault(word, 0)
        wordFrequency[word] = countWords + 1
    }
    println(wordFrequency)
}

fun products() {

    val product1 = Product("Apple", 5)
    val product2 = Product("Little egg", 6)
    val product3 = Product("Water", 1)
    val product4 = Product("Coke lines", 8)

    val inventory = ProductInventory()

    inventory.addProduct(product1)
    inventory.addProduct(product2)
    inventory.addProduct(product3)
    inventory.addProduct(product4)

    inventory.removeProduct(product4)
    inventory.showInventory()
}

