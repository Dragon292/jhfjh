package com.example.application

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.application.data.api.RetrofitClient
import com.example.application.data.models.Employee
import com.example.application.ui.theme.ApplicationTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    SimpleEmployeeApp()
                }
            }
        }
    }
}

@Composable
fun SimpleEmployeeApp() {
    var employees by remember { mutableStateOf<List<Employee>>(emptyList()) }
    var isLoading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    var apiStatus by remember { mutableStateOf("Не проверено") }

    val scope = rememberCoroutineScope()

    // Проверяем API при запуске
    LaunchedEffect(Unit) {
        checkApiHealth { status ->
            apiStatus = status
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "OLIMP HR System",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Статус API
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = if (apiStatus.contains("✅"))
                    MaterialTheme.colorScheme.primaryContainer
                else
                    MaterialTheme.colorScheme.errorContainer
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = apiStatus)

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "${employees.size} сотрудников",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Сотрудники",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Button(
                onClick = {
                    isLoading = true
                    error = null

                    scope.launch {
                        loadEmployees { loadedEmployees, success, errorMessage ->
                            employees = loadedEmployees
                            isLoading = false
                            error = errorMessage
                        }
                    }
                },
                enabled = !isLoading
            ) {
                Text(if (isLoading) "Загрузка..." else "Загрузить")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (isLoading && employees.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator()
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Загрузка данных...")
                }
            }
        } else if (error != null) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Ошибка",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.error
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = error!!,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            isLoading = true
                            error = null

                            scope.launch {
                                loadEmployees { loadedEmployees, success, errorMessage ->
                                    employees = loadedEmployees
                                    isLoading = false
                                    error = errorMessage
                                }
                            }
                        }
                    ) {
                        Text("Повторить")
                    }
                }
            }
        } else if (employees.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Данные не загружены")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Нажмите кнопку 'Загрузить'",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(employees) { employee ->
                    SimpleEmployeeCard(employee = employee)
                }
            }
        }
    }
}

@Composable
fun SimpleEmployeeCard(employee: Employee) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = employee.fullName,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            employee.email?.let { email ->
                Row {
                    Text("Email: ", fontWeight = FontWeight.SemiBold)
                    Text(email)
                }
                Spacer(modifier = Modifier.height(4.dp))
            }

            employee.mobilePhone?.let { phone ->
                Row {
                    Text("Телефон: ", fontWeight = FontWeight.SemiBold)
                    Text(phone)
                }
                Spacer(modifier = Modifier.height(4.dp))
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("ID: ${employee.personalNumber}", fontSize = 12.sp, color = MaterialTheme.colorScheme.secondary)

                employee.departmentCode?.let { dept ->
                    Text("Отдел: $dept", fontSize = 12.sp, color = MaterialTheme.colorScheme.secondary)
                }
            }
        }
    }
}

// Функция проверки здоровья API
private fun checkApiHealth(onResult: (String) -> Unit) {
    Thread {
        try {
            val url = java.net.URL("http://192.168.4.68:8000/api/health")
            val connection = url.openConnection() as java.net.HttpURLConnection
            connection.connectTimeout = 5000
            connection.readTimeout = 5000

            if (connection.responseCode == 200) {
                onResult("✅ API доступен")
            } else {
                onResult("❌ API ошибка: ${connection.responseCode}")
            }
        } catch (e: Exception) {
            onResult("❌ Ошибка подключения: ${e.message}")
        }
    }.start()
}

// Функция загрузки сотрудников
private suspend fun loadEmployees(onResult: (List<Employee>, Boolean, String?) -> Unit) {
    try {
        val response = RetrofitClient.apiService.getEmployees()

        if (response.isSuccessful) {
            val apiResponse = response.body()
            if (apiResponse?.success == true && apiResponse.data != null) {
                onResult(apiResponse.data, true, null)
            } else {
                onResult(emptyList(), false, apiResponse?.message ?: "Ошибка данных")
            }
        } else {
            onResult(emptyList(), false, "HTTP ошибка: ${response.code()}")
        }
    } catch (e: Exception) {
        onResult(emptyList(), false, "Ошибка: ${e.message}")
    }
}