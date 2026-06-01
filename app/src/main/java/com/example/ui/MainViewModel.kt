package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.NoteEntity
import com.example.data.NotesRepository
import com.example.data.PrepopulatedData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(private val repository: NotesRepository) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    init {
        viewModelScope.launch {
            if (repository.getNotesCount() == 0) {
                // Populate default data
                val mockNotes = mutableListOf<NoteEntity>()
                PrepopulatedData.subjects.forEach { subject ->
                    for (i in 1..4) {
                        mockNotes.add(
                            NoteEntity(
                                subjectCode = subject.code,
                                chapterCode = "CH$i",
                                chapterTitle = "Chapter $i: Core Concepts",
                                title = "Notes for ${subject.code} Chapter $i",
                                content = "Here are the comprehensive notes for ${subject.title}, Chapter $i.\n\n" +
                                        "1. Introduction to the basic principles.\n" +
                                        "2. Key formulas and derivations.\n" +
                                        "3. Practical applications in engineering.\n\n" +
                                        "This is placeholder content. Students and faculty can expand this section.",
                                downloadUrl = "mock_url"
                            )
                        )
                    }
                }
                repository.insertNotes(mockNotes)
            }
        }
    }

    val bookmarkedNotes: StateFlow<List<NoteEntity>> = repository.bookmarkedNotes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val recentlyViewedNotes: StateFlow<List<NoteEntity>> = repository.recentlyViewedNotes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val searchResults: StateFlow<List<NoteEntity>> = _searchQuery
        .flatMapLatest { query ->
            if (query.isBlank()) repository.allNotes else repository.searchNotes(query)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun getNotesBySubject(code: String) = repository.getNotesBySubject(code)

    fun getNoteById(id: Int) = repository.getNoteById(id)

    fun toggleBookmark(id: Int, currentStatus: Boolean) {
        viewModelScope.launch {
            repository.toggleBookmark(id, currentStatus)
        }
    }

    fun markAsRead(id: Int) {
        viewModelScope.launch {
            repository.markAsRead(id)
        }
    }
}
