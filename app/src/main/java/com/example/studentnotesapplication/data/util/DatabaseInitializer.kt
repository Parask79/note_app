package com.example.studentnotesapplication.data.util

import com.example.studentnotesapplication.data.entity.Student
import com.example.studentnotesapplication.data.entity.Teacher
import com.example.studentnotesapplication.data.repository.StudentRepository
import com.example.studentnotesapplication.data.repository.TeacherRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DatabaseInitializer @Inject constructor(
    private val studentRepository: StudentRepository,
    private val teacherRepository: TeacherRepository
) {
    
    suspend fun initializeDatabase() {
        // Add sample teacher
        val teacher = Teacher(
            email = "teacher@school.com",
            firstName = "John",
            lastName = "Doe",
            password = "password123"
        )
        val teacherId = teacherRepository.insertTeacher(teacher)
        
        // Add sample student
        val student = Student(
            rollNumber = "ST001",
            email = "student@school.com",
            firstName = "Jane",
            lastName = "Smith",
            password = "password123"
        )
        val studentId = studentRepository.insertStudent(student)
    }
}
