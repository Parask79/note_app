package com.example.studentnotesapplication.data.dao

import androidx.room.*
import com.example.studentnotesapplication.data.entity.Student
import kotlinx.coroutines.flow.Flow

@Dao
interface StudentDao {
    
    @Query("SELECT * FROM student")
    fun getAllStudents(): Flow<List<Student>>
    
    @Query("SELECT * FROM student WHERE id = :id")
    suspend fun getStudentById(id: Int): Student?
    
    @Query("SELECT * FROM student WHERE email_id = :email AND password = :password")
    suspend fun authenticateStudent(email: String, password: String): Student?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStudent(student: Student): Long
    
    @Update
    suspend fun updateStudent(student: Student)
    
    @Delete
    suspend fun deleteStudent(student: Student)
    
    @Query("SELECT * FROM student WHERE roll_number = :rollNumber")
    suspend fun getStudentByRollNumber(rollNumber: String): Student?
}
