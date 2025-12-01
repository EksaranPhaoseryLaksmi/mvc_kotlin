package com.example.mvc_kotlin.controllers

import com.example.mvc_kotlin.models.Project

object ProjectController {
    private val projects = mutableListOf<Project>()

    fun getAll() = projects.toList()

    fun addProject(project: Project) {
        projects.add(0, project)
    }
}