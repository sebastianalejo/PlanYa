package com.example.planya.domain.model

const val REPORT_MIN_TEXT = 10
const val REPORT_MAX_TEXT = 500

data class ReportTarget(
    val type: ReportTargetType,
    val planId: String,
    val planTitle: String?,
    val messageId: String? = null,
    val messageAuthor: String? = null
)

data class ReportReceipt(
    val id: String,
    val status: ReportStatus,
    val createdAt: Long,
    val targetType: ReportTargetType,
    val planId: String,
    val planTitle: String?,
    val reason: ReportReason
) {
    val shortCode: String get() = id.replace("-", "").take(4).uppercase()
}

fun reportTextLength(text: String): Int = text.trim().let { it.codePointCount(0, it.length) }

fun reportDescriptionError(text: String): String? {
    val length = reportTextLength(text)
    return when {
        length == 0 -> "Describe lo ocurrido"
        length < REPORT_MIN_TEXT -> "Escribe al menos $REPORT_MIN_TEXT caracteres (llevas $length)"
        length > REPORT_MAX_TEXT -> "Máximo $REPORT_MAX_TEXT caracteres (llevas $length)"
        else -> null
    }
}

class ReportRejectedException(val code: String?, message: String) : IllegalStateException(message)

class ReportConflictException(message: String) : IllegalStateException(message)

class ReportNetworkException(message: String) : IllegalStateException(message)
