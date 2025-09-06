package com.example.studentnotesapplication.data.repository

import com.example.studentnotesapplication.data.api.ApiService
import com.example.studentnotesapplication.data.api.TeacherApiModel
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ApiRepository @Inject constructor(
    private val apiService: ApiService
) {
    
    suspend fun getTeachers(page: Int = 1): Result<List<TeacherApiModel>> {
        return try {
            val response = apiService.getTeachers(page)
            Result.success(response.data)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
