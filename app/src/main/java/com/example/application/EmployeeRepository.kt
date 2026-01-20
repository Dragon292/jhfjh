package com.example.application.data.repository

import com.example.application.data.api.RetrofitClient
import com.example.application.data.models.ApiResponse
import com.example.application.data.models.Employee

class EmployeeRepository {
    private val apiService = RetrofitClient.apiService

    // Получить сотрудников с пагинацией
    suspend fun getEmployees(page: Int = 0, limit: Int = 10): Result<List<Employee>> {
        return try {
            val response = apiService.getEmployees(skip = page * limit, limit = limit)
            if (response.isSuccessful) {
                val apiResponse = response.body()
                if (apiResponse?.success == true && apiResponse.data != null) {
                    Result.success(apiResponse.data)
                } else {
                    Result.failure(Exception(apiResponse?.message ?: "Ошибка загрузки данных"))
                }
            } else {
                Result.failure(Exception("HTTP ошибка: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Получить одного сотрудника
    suspend fun getEmployeeById(id: Int): Result<Employee> {
        return try {
            val response = apiService.getEmployeeById(id)
            if (response.isSuccessful) {
                val apiResponse = response.body()
                if (apiResponse?.success == true && apiResponse.data?.isNotEmpty() == true) {
                    Result.success(apiResponse.data.first())
                } else {
                    Result.failure(Exception("Сотрудник не найден"))
                }
            } else {
                Result.failure(Exception("HTTP ошибка: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Проверка здоровья API
    suspend fun checkHealth(): Result<Boolean> {
        return try {
            val response = apiService.getHealth()
            if (response.isSuccessful && response.body() != null) {
                Result.success(true)
            } else {
                Result.failure(Exception("API недоступен"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}