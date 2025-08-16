package com.example.challengeself.storage.Room_db

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


class NoteViewModel(app: Application) : AndroidViewModel(app) {

    private val noteDao = NoteDataBaseProvider.getDatabase(app).noteDao()

    // Collect flow as StateFlow with initial empty list
    val notes = noteDao.getAllNotes()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun insertAdd(title: String, content: String) = viewModelScope.launch {
        noteDao.insertNote(NoteData(title = title, content = content))
    }

    fun update(note: NoteData) = viewModelScope.launch {
        noteDao.updateNote(note)
    }

    fun delete(note: NoteData) = viewModelScope.launch {
        noteDao.deleteNote(note)
    }
}
