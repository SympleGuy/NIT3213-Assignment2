package com.example.assignment2.data.model

import com.google.gson.annotations.SerializedName

data class DashboardResponse(
    @SerializedName("entities") val entities: List<DashboardEntity>,
    @SerializedName("entityTotal") val entityTotal: Int
)