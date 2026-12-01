package com.example.planya.domain.repository

import com.example.planya.domain.model.ReportReason
import com.example.planya.domain.model.ReportReceipt
import com.example.planya.domain.model.ReportTarget

interface ReportProblemRepository {
    suspend fun create(target: ReportTarget, reason: ReportReason, description: String, requestId: String): ReportReceipt
}
