package com.example.application.data.models

import com.google.gson.annotations.SerializedName

data class Employee(
    @SerializedName("PersonalNumber") val personalNumber: Int,
    @SerializedName("FullName") val fullName: String,
    @SerializedName("Email") val email: String?,
    @SerializedName("MobilePhone") val mobilePhone: String?,
    @SerializedName("DepartmentCode") val departmentCode: Int?
)