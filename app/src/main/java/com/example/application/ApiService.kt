import retrofit2.http.*
import retrofit2.Response

interface ApiService {
    @GET("employee")
    suspend fun getEmployees(): List<Employee>
}