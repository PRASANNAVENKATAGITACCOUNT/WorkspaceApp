package com.learning.ai

import androidx.compose.runtime.toMutableStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.learning.core.KtorClient
import com.learning.core.Message
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class State(
    val userText: String="",
    val listOfMessages: List<Message> = emptyList()
)

class ChatScreenViewmodel : ViewModel() {

    private var _chatState = MutableStateFlow(State())
    val chatState = _chatState.asStateFlow()

    private val client = KtorClient()


    fun sendMessageToAI(message: String){
        viewModelScope.launch {
            val messages = _chatState.value.listOfMessages.toMutableList()
            messages.add(Message("user",message))
            val response = client.getMessages(messages)
            val result = response.choices.map { it.message }.toMutableStateList()

            updateData(messages+result)
        }
    }

    fun updateUserText(text: String){
        _chatState.update { state ->
            State(text,state.listOfMessages)
        }
    }


    private fun updateData(listOfMessages: List<Message>){
        _chatState.update { state->
            State(state.userText,listOfMessages)
        }
    }

}



