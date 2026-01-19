package com.example.application

import Employee
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class EmployeeViewModel : ViewModel() {
    private val _users = MutableLiveData<List<Employee>>()
    val users: LiveData<List<Employee>> = _users

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    fun fetchEmployees() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val response = RetrofitClient.apiService.getEmployees()
                _users.value = response
            } catch (e: Exception) {
                _error.value = e.message ?: "Ошибка загрузки данных"
            } finally {
                _isLoading.value = false
            }
        }
    }

//    fun createEmployee(emp: Employee) {
//        viewModelScope.launch {
//            try {
//                RetrofitClient.apiService.createEmployee(emp)
//                fetchEmployees() // Обновляем список
//            } catch (e: Exception) {
//                _error.value = e.message ?: "Ошибка создания пользователя"
//            }
//        }
//    }
}