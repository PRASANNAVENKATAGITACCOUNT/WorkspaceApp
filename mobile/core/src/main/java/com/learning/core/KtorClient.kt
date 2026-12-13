package com.learning.core

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

class KtorClient{

//    private val httpClient = HttpClient(Android){
//        install(ContentNegotiation){
//            json(Json {
//                ignoreUnknownKeys=true
//                isLenient = true
//                prettyPrint=true
//                encodeDefaults = true
//            })
//        }
//    }
//
    suspend fun getMessages(listOfMessages: List<Message>) : ChatResponse = withContext(Dispatchers.IO) {
        //val chatRequest = ChatRequest(LLM_MODEL,listOfMessages)
        val response = async {
//            httpClient.post(URL) {
//                header(HttpHeaders.Authorization, "Bearer $API_KEY")
//                contentType(ContentType.Application.Json)
//                setBody(chatRequest)
//            }.body<ChatResponse>()
            delay(1000)
            ChatResponse()
        }
        return@withContext response.await()
    }


}