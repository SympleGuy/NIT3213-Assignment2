package com.example.assignment2.data.model

import com.google.gson.annotations.SerializedName

data class DashboardEntity(
    @SerializedName("event") val event: String?,
    @SerializedName("startYear") val startYear: Int?,
    @SerializedName("endYear") val endYear: Int?,
    @SerializedName("location") val location: String?,
    @SerializedName("keyFigure") val keyFigure: String?,
    @SerializedName("description") val description: String?
)