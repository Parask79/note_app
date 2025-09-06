package com.example.studentnotesapplication.data.repository

import com.example.studentnotesapplication.data.dao.NoteDao
import com.example.studentnotesapplication.data.entity.Note
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NoteRepository @Inject constructor(
    private val noteDao: NoteDao
) {
    
    fun getAllNotes(): Flow<List<Note>> = noteDao.getAllNotes()
    
    suspend fun getNoteById(id: Int): Note? = noteDao.getNoteById(id)
    
    fun getNotesByStudent(studentId: Int): Flow<List<Note>> = noteDao.getNotesByStudent(studentId)
    
    fun getNotesByTeacher(teacherId: Int): Flow<List<Note>> = noteDao.getNotesByTeacher(teacherId)
    
    fun getAllNotesForTeacher(teacherId: Int): Flow<List<Note>> = noteDao.getAllNotesForTeacher(teacherId)
    
    suspend fun insertNote(note: Note): Long = noteDao.insertNote(note)
    
    suspend fun updateNote(note: Note) = noteDao.updateNote(note)
    
    suspend fun deleteNote(note: Note) = noteDao.deleteNote(note)
    
    suspend fun updateNoteMark(noteId: Int, mark: Int) = noteDao.updateNoteMark(noteId, mark)
}
