package com.seenu.dev.android.analyticsandreports.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.seenu.dev.android.analyticsandreports.CustomApplication
import com.seenu.dev.android.analyticsandreports.repository.NotesRepository
import com.seenu.dev.android.analyticsandreports.room.Note
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NotesListViewModel : ViewModel() {

    private val repository = NotesRepository(CustomApplication.getDatabase().notesDao)

    val notes: StateFlow<List<Note>> = repository.getAllNotes()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _showDialog = MutableStateFlow(false)
    val showDialog: StateFlow<Boolean> = _showDialog.asStateFlow()

    private val _editingNote = MutableStateFlow<Note?>(null)
    val editingNote: StateFlow<Note?> = _editingNote.asStateFlow()

    fun showAddDialog() {
        _editingNote.value = null
        _showDialog.value = true
    }

    fun showEditDialog(note: Note) {
        _editingNote.value = note
        _showDialog.value = true
    }

    fun dismissDialog() {
        _showDialog.value = false
        _editingNote.value = null
    }

    fun saveNote(title: String, content: String) {
        viewModelScope.launch {
            val note = _editingNote.value
            if (note != null) {
                repository.updateNote(
                    note.copy(
                        title = title,
                        content = content,
                        lastModifiedAt = System.currentTimeMillis()
                    )
                )
            } else {
                repository.insertNote(
                    Note(
                        title = title,
                        content = content
                    )
                )
            }
            dismissDialog()
        }
    }

    fun deleteNote(id: Long) {
        viewModelScope.launch {
            repository.deleteNote(id)
        }
    }
}