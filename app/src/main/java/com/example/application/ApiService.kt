package com.example.application.data.api

import com.example.application.data.models.ApiResponse
import com.example.application.data.models.Employee
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("employees")
    suspend fun getEmployees(
        @Query("skip") skip: Int = 0,
        @Query("limit") limit: Int = 100
    ): Response<ApiResponse<Employee>>
}