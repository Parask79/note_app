package com.example.studentnotesapplication.data.api

import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    
    @GET("users")
    suspend fun getTeachers(
        @Query("page") page: Int = 1
    ): ApiResponse
}
