package com.example.application.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.application.data.repository.EmployeeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class EmployeeViewModel : ViewModel() {
    private val repository = EmployeeRepository()

    private val _employees = MutableStateFlow<List<com.example.application.data.models.Employee>>(emptyList())
    val employees: StateFlow<List<com.example.application.data.models.Employee>> = _employees.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _apiStatus = MutableStateFlow("Проверка...")
    val apiStatus: StateFlow<String> = _apiStatus.asStateFlow()

    init {
        checkApiHealth()
        loadEmployees()
    }

    private fun checkApiHealth() {
        viewModelScope.launch {
            val result = repository.checkHealth()
            _apiStatus.value = if (result.isSuccess) {
                "✅ API доступен"
            } else {
                "❌ API недоступен"
            }
        }
    }

    fun loadEmployees() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            val result = repository.getEmployees()

            result.onSuccess { employeesList ->
                _employees.value = employeesList
            }.onFailure { exception ->
                _error.value = "Ошибка: ${exception.message}"
            }

            _isLoading.value = false
        }
    }

    fun refresh() {
        _employees.value = emptyList()
        loadEmployees()
    }
}