package com.example.studentnotesapplication.data.repository

import com.example.studentnotesapplication.data.dao.TeacherDao
import com.example.studentnotesapplication.data.entity.Teacher
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TeacherRepository @Inject constructor(
    private val teacherDao: TeacherDao
) {
    
    fun getAllTeachers(): Flow<List<Teacher>> = teacherDao.getAllTeachers()
    
    suspend fun getTeacherById(id: Int): Teacher? = teacherDao.getTeacherById(id)
    
    suspend fun authenticateTeacher(email: String, password: String): Teacher? =
        teacherDao.authenticateTeacher(email, password)
    
    suspend fun insertTeacher(teacher: Teacher): Long = teacherDao.insertTeacher(teacher)
    
    suspend fun updateTeacher(teacher: Teacher) = teacherDao.updateTeacher(teacher)
    
    suspend fun deleteTeacher(teacher: Teacher) = teacherDao.deleteTeacher(teacher)
}
