package com.example.planya.domain.repository

import com.example.planya.domain.model.ChatMessage
import com.example.planya.domain.model.ChatPage

interface ChatRepository {
    suspend fun latest(planId: String): ChatPage

    suspend fun older(planId: String, cursor: String): ChatPage

    suspend fun newer(planId: String, cursor: String): ChatPage

    suspend fun send(planId: String, text: String, clientMessageId: String): ChatMessage
}
