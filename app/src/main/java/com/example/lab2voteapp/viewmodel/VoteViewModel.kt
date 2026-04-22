package com.example.lab2voteapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab2voteapp.model.VoteOption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class VoteViewModel : ViewModel() {

    private var nextId = 1

    private val _items = MutableStateFlow<List<VoteOption>>(emptyList())

    val items: StateFlow<List<VoteOption>> = _items
        .map { list -> list.sortedByDescending { it.votes } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val leader: StateFlow<VoteOption?> = _items
        .map { list ->
            val maxVotes = list.maxOfOrNull { it.votes } ?: 0
            if (maxVotes == 0) null else list.maxByOrNull { it.votes }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    fun addOption(title: String) {
        val trimmed = title.trim()
        if (trimmed.isEmpty()) return

        val newItem = VoteOption(
            id = nextId++,
            title = trimmed,
            votes = 0
        )

        _items.value = _items.value + newItem
    }

    fun vote(id: Int) {
        _items.value = _items.value.map { item ->
            if (item.id == id) item.copy(votes = item.votes + 1)
            else item
        }
    }
}