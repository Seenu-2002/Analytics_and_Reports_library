package com.seenu.dev.android.analyticsandreports.repository

import com.seenu.dev.android.analyticsandreports.room.Note
import com.seenu.dev.android.analyticsandreports.room.NotesDao
import kotlinx.coroutines.flow.Flow

class NotesRepository(private val notesDao: NotesDao) {

    fun getAllNotes(): Flow<List<Note>> = notesDao.getAllNotes()

    suspend fun getNoteById(id: Long): Note? = notesDao.getNoteById(id)

    suspend fun insertNote(note: Note): Long = notesDao.insertNote(note)

    suspend fun updateNote(note: Note) = notesDao.updateNote(note)

    suspend fun deleteNote(id: Long) = notesDao.deleteNoteById(id)
}
