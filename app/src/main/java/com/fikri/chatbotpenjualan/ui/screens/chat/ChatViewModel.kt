package com.fikri.chatbotpenjualan.ui.screens.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.fikri.chatbotpenjualan.data.model.FeedbackPesan
import com.fikri.chatbotpenjualan.data.model.Percakapan
import com.fikri.chatbotpenjualan.data.model.StatusPercakapan
import com.fikri.chatbotpenjualan.data.repository.ChatRepository
import com.fikri.chatbotpenjualan.data.repository.ChatStreamEvent
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Locale

enum class ChatHistoryFilter {
    Semua,
    Berlangsung,
    Selesai,
    Kosong,
}

data class ChatUiState(
    val percakapanList: List<Percakapan> = emptyList(),
    val activePercakapanId: String = "",
    val isTyping: Boolean = false,
    val openRagIds: Set<String> = setOf("msg-3"),
    val historyQuery: String = "",
    val historyFilter: ChatHistoryFilter = ChatHistoryFilter.Semua,
) {
    val activePercakapan: Percakapan?
        get() = percakapanList.find { it.id == activePercakapanId } ?: percakapanList.firstOrNull()

    val filteredPercakapan: List<Percakapan>
        get() {
            if (historyFilter == ChatHistoryFilter.Kosong) return emptyList()
            val q = historyQuery.trim().lowercase(Locale.forLanguageTag("id-ID"))
            return percakapanList.filter { item ->
                val matchStatus = when (historyFilter) {
                    ChatHistoryFilter.Semua -> true
                    ChatHistoryFilter.Berlangsung -> item.status == StatusPercakapan.Berlangsung
                    ChatHistoryFilter.Selesai -> item.status == StatusPercakapan.Selesai
                    ChatHistoryFilter.Kosong -> false
                }
                val firstMsg = item.pesan.firstOrNull()?.teks.orEmpty()
                val lastMsg = item.pesan.lastOrNull()?.teks.orEmpty()
                val matchQuery = q.isEmpty() ||
                    item.judul.lowercase(Locale.forLanguageTag("id-ID")).contains(q) ||
                    firstMsg.lowercase(Locale.forLanguageTag("id-ID")).contains(q) ||
                    lastMsg.lowercase(Locale.forLanguageTag("id-ID")).contains(q)
                matchStatus && matchQuery
            }
        }
}

/**
 * ViewModel khusus alur percakapan dan riwayat chat.
 * Hanya bergantung pada interface [ChatRepository] tanpa mengetahui implementasi konkretnya.
 */
class ChatViewModel(
    private val chatRepository: ChatRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        ChatUiState(
            percakapanList = chatRepository.percakapanList.value,
            activePercakapanId = chatRepository.percakapanList.value.firstOrNull()?.id.orEmpty(),
        ),
    )
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    init {
        chatRepository.percakapanList
            .onEach { list ->
                _uiState.update { current ->
                    val resolvedActiveId = current.activePercakapanId.ifEmpty {
                        list.firstOrNull()?.id.orEmpty()
                    }
                    current.copy(
                        percakapanList = list,
                        activePercakapanId = resolvedActiveId,
                    )
                }
            }
            .launchIn(viewModelScope)
    }

    fun sendMessage(text: String, userName: String, targetConvId: String? = null) {
        val convId = targetConvId ?: _uiState.value.activePercakapan?.id.orEmpty()
        if (convId.isEmpty()) return

        viewModelScope.launch {
            chatRepository.sendMessageStream(convId, text, userName).collect { event ->
                when (event) {
                    is ChatStreamEvent.SearchingContext -> {
                        _uiState.update { it.copy(isTyping = true) }
                    }
                    is ChatStreamEvent.Completed,
                    is ChatStreamEvent.Error,
                    -> {
                        _uiState.update { it.copy(isTyping = false) }
                    }
                    is ChatStreamEvent.UserMessageSaved,
                    is ChatStreamEvent.TokenDelta,
                    -> Unit
                }
            }
        }
    }

    fun startNewConversation(userName: String, initialPrompt: String? = null) {
        val previousId = _uiState.value.activePercakapanId.ifEmpty { null }
        viewModelScope.launch {
            val newConv = chatRepository.startNewConversation(
                userName = userName,
                previousActiveId = previousId,
                initialPrompt = initialPrompt,
            )
            _uiState.update { it.copy(activePercakapanId = newConv.id) }
            val trimmed = initialPrompt?.trim().orEmpty()
            if (trimmed.isNotEmpty()) {
                sendMessage(text = trimmed, userName = userName, targetConvId = newConv.id)
            }
        }
    }

    fun selectPercakapan(percakapanId: String) {
        viewModelScope.launch {
            val found = chatRepository.getPercakapanById(percakapanId)
            _uiState.update { it.copy(activePercakapanId = found?.id ?: percakapanId) }
        }
    }

    fun toggleFeedback(pesanId: String, vote: FeedbackPesan) {
        val convId = _uiState.value.activePercakapan?.id ?: return
        viewModelScope.launch {
            chatRepository.toggleFeedback(convId, pesanId, vote)
        }
    }

    fun toggleRag(pesanId: String) {
        _uiState.update { current ->
            val updated = if (pesanId in current.openRagIds) {
                current.openRagIds - pesanId
            } else {
                current.openRagIds + pesanId
            }
            current.copy(openRagIds = updated)
        }
    }

    fun updateHistoryQuery(query: String) {
        _uiState.update { it.copy(historyQuery = query) }
    }

    fun selectHistoryFilter(filter: ChatHistoryFilter) {
        _uiState.update { it.copy(historyFilter = filter) }
    }

    companion object {
        fun provideFactory(chatRepository: ChatRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    require(modelClass.isAssignableFrom(ChatViewModel::class.java)) {
                        "Unknown ViewModel class: ${modelClass.name}"
                    }
                    return ChatViewModel(chatRepository = chatRepository) as T
                }
            }
    }
}
