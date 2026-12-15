package com.fikri.chatbotpenjualan.data.repository

import com.fikri.chatbotpenjualan.data.model.FeedbackPesan
import com.fikri.chatbotpenjualan.data.model.Percakapan
import com.fikri.chatbotpenjualan.data.model.PesanChat
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

/**
 * Event bertahap untuk mendukung respons streaming RAG + LLM maupun simulasi mock.
 */
sealed interface ChatStreamEvent {
    data class UserMessageSaved(val pesan: PesanChat) : ChatStreamEvent
    data object SearchingContext : ChatStreamEvent
    data class TokenDelta(val pesanId: String, val accumulatedText: String) : ChatStreamEvent
    data class Completed(val botMessage: PesanChat) : ChatStreamEvent
    data class Error(val message: String, val cause: Throwable? = null) : ChatStreamEvent
}

/**
 * Kontrak percakapan asisten belanja AI (siap untuk implementasi RAG + LLM asli).
 */
interface ChatRepository {
    val percakapanList: StateFlow<List<Percakapan>>

    suspend fun getPercakapanList(): List<Percakapan>

    suspend fun getPercakapanById(percakapanId: String): Percakapan?

    fun observePercakapanById(percakapanId: String): Flow<Percakapan?>

    suspend fun startNewConversation(
        userName: String,
        previousActiveId: String? = null,
        initialPrompt: String? = null,
    ): Percakapan

    suspend fun toggleFeedback(
        percakapanId: String,
        pesanId: String,
        vote: FeedbackPesan,
    )

    fun sendMessageStream(
        percakapanId: String,
        text: String,
        userName: String,
    ): Flow<ChatStreamEvent>

    suspend fun sendMessage(
        percakapanId: String,
        text: String,
        userName: String,
    ): PesanChat
}
