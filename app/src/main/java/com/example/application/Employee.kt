package com.example.application.data.models

import com.google.gson.annotations.SerializedName

data class Employee(
    @SerializedName("PersonalNumber")
    val personalNumber: Int,

    @SerializedName("FullName")
    val fullName: String,

    @SerializedName("DepartmentCode")
    val departmentCode: Int? = null,

    @SerializedName("PositionCode")
    val positionCode: Int? = null,

    @SerializedName("WorkPhone")
    val workPhone: String? = null,

    @SerializedName("MobilePhone")
    val mobilePhone: String? = null,

    @SerializedName("OfficeNumber")
    val officeNumber: String? = null,

    @SerializedName("Email")
    val email: String? = null,

    @SerializedName("BirthDate")
    val birthDate: String? = null,

    @SerializedName("PasswordHash")
    val passwordHash: String? = null,

    @SerializedName("AdditionalInfo")
    val additionalInfo: String? = null
)

// Health response
data class HealthResponse(
    @SerializedName("status") val status: String,
    @SerializedName("database") val database: String
)