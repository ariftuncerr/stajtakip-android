package com.stajtakip.view.home.home.adapter

data class UpcomingCard(
    val companyName: String,
    val applicationTitle: String,
    val startDate : Date,
    val endDate : Date,
    val totalStage: Int,
    val currentStage: Int,
    val currentStageName: String
)
data class Date(
    val day: Int,
    val month: Month,
    val year: Int
)



