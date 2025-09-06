package com.example.studentnotesapplication.data.dao

import androidx.room.*
import com.example.studentnotesapplication.data.entity.Teacher
import kotlinx.coroutines.flow.Flow

@Dao
interface TeacherDao {
    
    @Query("SELECT * FROM teacher")
    fun getAllTeachers(): Flow<List<Teacher>>
    
    @Query("SELECT * FROM teacher WHERE id = :id")
    suspend fun getTeacherById(id: Int): Teacher?
    
    @Query("SELECT * FROM teacher WHERE email_id = :email AND password = :password")
    suspend fun authenticateTeacher(email: String, password: String): Teacher?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTeacher(teacher: Teacher): Long
    
    @Update
    suspend fun updateTeacher(teacher: Teacher)
    
    @Delete
    suspend fun deleteTeacher(teacher: Teacher)
}
