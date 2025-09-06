package com.example.studentnotesapplication.data.repository

import com.example.studentnotesapplication.data.dao.StudentDao
import com.example.studentnotesapplication.data.entity.Student
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StudentRepository @Inject constructor(
    private val studentDao: StudentDao
) {
    
    fun getAllStudents(): Flow<List<Student>> = studentDao.getAllStudents()
    
    suspend fun getStudentById(id: Int): Student? = studentDao.getStudentById(id)
    
    suspend fun authenticateStudent(email: String, password: String): Student? =
        studentDao.authenticateStudent(email, password)
    
    suspend fun insertStudent(student: Student): Long = studentDao.insertStudent(student)
    
    suspend fun updateStudent(student: Student) = studentDao.updateStudent(student)
    
    suspend fun deleteStudent(student: Student) = studentDao.deleteStudent(student)
    
    suspend fun getStudentByRollNumber(rollNumber: String): Student? =
        studentDao.getStudentByRollNumber(rollNumber)
}
