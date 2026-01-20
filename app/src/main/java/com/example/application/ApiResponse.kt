package com.example.application.data.models

import com.google.gson.annotations.SerializedName

// Основной ответ API
data class ApiResponse<T>(
    @SerializedName("success") val success: Boolean,
    @SerializedName("message") val message: String?,
    @SerializedName("data") val data: List<T>?,
    @SerializedName("total") val total: Int?,
    @SerializedName("skip") val skip: Int?,
    @SerializedName("limit") val limit: Int?,
    @SerializedName("count") val count: Int?,
    @SerializedName("error") val error: String?
)