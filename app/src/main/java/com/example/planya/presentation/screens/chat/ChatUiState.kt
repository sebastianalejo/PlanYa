package com.example.planya.presentation.screens.chat

import com.example.planya.domain.model.ChatBlockReason
import com.example.planya.domain.model.ChatMessage

enum class OutgoingStatus { SENDING, FAILED }

data class OutgoingMessage(
    val clientMessageId: String,
    val text: String,
    val status: OutgoingStatus,
    val error: String? = null
)

data class ChatUiState(
    val planTitle: String? = null,
    val messages: List<ChatMessage> = emptyList(),
    val outgoing: List<OutgoingMessage> = emptyList(),
    val draft: String = "",
    val loading: Boolean = true,
    val loaded: Boolean = false,
    val refreshing: Boolean = false,
    val loadingOlder: Boolean = false,
    val olderKey: String? = null,
    val error: String? = null,
    val refreshError: String? = null,
    val olderError: String? = null,
    val chatExpiresAt: Long? = null,
    val clockOffsetSeconds: Long = 0,
    val isHost: Boolean = false,
    val hostId: String? = null,
    val blocked: ChatBlockReason? = null,
    val blockedMessage: String? = null,
    val requiresLogin: Boolean = false,
    val lastUpdatedMillis: Long? = null
) {
    fun secondsLeft(nowMillis: Long): Long? = chatExpiresAt?.let { it - (nowMillis / 1000 + clockOffsetSeconds) }

    val canWrite: Boolean get() = loaded && blocked == null && !requiresLogin
}
