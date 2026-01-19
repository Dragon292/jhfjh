import java.sql.Date

data class Employee(
    val fullName: String,
    val departmentCode: Int,
    val positionCode: Int,
    val workPhone: String,
    val mobilePhone: String,
    val officeNumber: String,
    val email: String,
    val birthDate: Date,
    val passwordHash: String,
    val additionalInfo: String,
    val personalNumber: Int
)

data class ApiResponse<T>(
    val success: Boolean,
    val data: T,
    val message: String? = null
)