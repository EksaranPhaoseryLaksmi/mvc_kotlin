package com.example.mvc_kotlin.models

enum class TaskStatus { DONE, IN_PROGRESS, TODO }

data class Task(
    val id: String,
    val title: String,
    val description: String,  // added description
    val time: String,
    val status: TaskStatus
)
