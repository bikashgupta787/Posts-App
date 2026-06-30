package com.example.postapp

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.net.URL
import javax.net.ssl.HttpsURLConnection

suspend fun fetchPosts():List<Post> {
    return withContext(Dispatchers.IO){
        val url = URL("https://jsonplaceholder.typicode.com/posts")
        val connection = url.openConnection() as HttpsURLConnection

        try {
            connection.requestMethod = "GET"
            connection.connectTimeout = 10_000
            connection.readTimeout = 10_000

            val responseCode = connection.responseCode

            if (responseCode !in 200..299){
                throw Exception("Server returned HTTP $responseCode")
            }

            val jsonText = connection.inputStream
                .bufferedReader()
                .use { reader -> reader.readText() }

            parsePost(jsonText)
        } finally {
            connection.disconnect()
        }
    }
}

private fun parsePost(jsonText:String):List<Post>{
    val jsonArray = JSONArray(jsonText)

    return buildList {
        for (index in  0 until jsonArray.length()) {
            val jsonPost = jsonArray.getJSONObject(index)

            add(
                Post(
                    id = jsonPost.getInt("id"),
                    title = jsonPost.getString("title"),
                    body = jsonPost.getString("body")
                )
            )
        }
    }
}