package com.example.handin3

open class FrontPage(author:String, title:String): RedditPost(author, title) {

    fun redditPostList() {
        var listOfPosts = mutableListOf<RedditPost>()

        fun removeRedditPost(id: Int) {
            listOfPosts.removeAt(id)
        }
    }
}