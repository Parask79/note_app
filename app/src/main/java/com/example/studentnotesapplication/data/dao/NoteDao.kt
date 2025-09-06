package com.example.studentnotesapplication.data.dao

import androidx.room.*
import com.example.studentnotesapplication.data.entity.Note
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {
    
    @Query("SELECT * FROM notes ORDER BY created_at DESC")
    fun getAllNotes(): Flow<List<Note>>
    
    @Query("SELECT * FROM notes WHERE id = :id")
    suspend fun getNoteById(id: Int): Note?
    
    @Query("SELECT * FROM notes WHERE student_id = :studentId ORDER BY created_at DESC")
    fun getNotesByStudent(studentId: Int): Flow<List<Note>>
    
    @Query("SELECT * FROM notes WHERE teacher_id = :teacherId ORDER BY created_at DESC")
    fun getNotesByTeacher(teacherId: Int): Flow<List<Note>>
    
    @Query("SELECT * FROM notes WHERE teacher_id = :teacherId ORDER BY created_at DESC")
    fun getAllNotesForTeacher(teacherId: Int): Flow<List<Note>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: Note): Long
    
    @Update
    suspend fun updateNote(note: Note)
    
    @Delete
    suspend fun deleteNote(note: Note)
    
    @Query("UPDATE notes SET mark = :mark WHERE id = :noteId")
    suspend fun updateNoteMark(noteId: Int, mark: Int)
}
