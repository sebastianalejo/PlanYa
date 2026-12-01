package com.example.planya.domain.model

const val MAX_CHAT_TEXT = 1000

const val CHAT_WINDOW_SECONDS = 2 * 60 * 60L

data class ChatMessage(
    val id: String,
    val planId: String,
    val senderId: String,
    val senderName: String,
    val text: String,
    val createdAtMillis: Long,
    val cursor: String,
    val clientMessageId: String? = null
)

data class ChatPage(
    val messages: List<ChatMessage>,
    val olderKey: String?,
    val newerKey: String?,
    val chatExpiresAt: Long,
    val serverTimeSeconds: Long,
    val planTitle: String?,
    val isHost: Boolean,
    val hostId: String? = null
)

enum class ChatBlockReason { NOT_MEMBER, PLAN_CANCELLED, CHAT_CLOSED, NO_SCHEDULE, PLAN_NOT_FOUND }

class ChatBlockedException(val reason: ChatBlockReason, message: String) : IllegalStateException(message)

fun mergeChatMessages(current: List<ChatMessage>, incoming: List<ChatMessage>): List<ChatMessage> =
    (current + incoming).associateBy { it.id }.values.sortedBy { it.cursor }

fun chatRemainingLabel(seconds: Long): String = when {
    seconds <= 0 -> "cerrado"
    seconds < 60 -> "menos de 1 min"
    seconds < 3600 -> "${(seconds + 59) / 60} min"
    else -> {
        val minutes = (seconds + 59) / 60
        "${minutes / 60} h ${(minutes % 60).toString().padStart(2, '0')} min"
    }
}
