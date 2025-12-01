package com.example.mvc_kotlin.models

data class Project(
    val id: String,
    val group: String,
    val name: String,
    val description: String,
    val startDate: Long,
    val endDate: Long
)