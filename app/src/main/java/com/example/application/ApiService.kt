package com.example.application.data.api

import com.example.application.data.models.Employee
import com.example.application.data.models.ApiResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    // Получить сотрудников с пагинацией
    @GET("employees")
    suspend fun getEmployees(
        @Query("skip") skip: Int = 0,
        @Query("limit") limit: Int = 100
    ): Response<ApiResponse<Employee>>

    // Получить одного сотрудника
    @GET("employees/{id}")
    suspend fun getEmployeeById(@Path("id") id: Int): Response<ApiResponse<Employee>>

    // Health check endpoint
    @GET("health")
    suspend fun getHealth(): Response<Map<String, String>>
}