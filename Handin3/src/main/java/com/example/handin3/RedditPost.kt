package com.example.handin3

import java.time.LocalDate

open class RedditPost (
    val author: String,
    val title: String) : Comparable<RedditPost>{

    private val getDate = LocalDate.now()

    private var upvoteBalance: Int = 1

    override fun compareTo(other: RedditPost): Int {
        return other.upvoteBalance - this.upvoteBalance
    }

    fun displayDetails():String {
        return "Author: $author, Title: $title, Date of upload: $getDate, Current uploads: $upvoteBalance"
    }

}