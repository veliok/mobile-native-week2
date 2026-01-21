package com.example.week2.ui

import com.example.week2.domain.*
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel

class TaskViewModel : ViewModel() {
    // Yksityinen mutable state
    private var _tasks by mutableStateOf(listOf<Task>())

    // Toinen boolean state filtteröintiä varten, ettei alkuperäistä listaa muuteta
    private var _doneTasks by mutableStateOf(false)

    // Julkinen read-only state ja getter molemmille
    val tasks: List<Task> get() = _tasks
    val doneTasks: Boolean get() = _doneTasks

    // Mock datan init
    init {
        _tasks = mockTasks
    }

    // Funktiot
    fun addTask(task: Task) {
        _tasks = _tasks + task
    }

    fun toggleDone(id: Int) {
        _tasks = _tasks.map {
            if (it.id == id) it.copy(done = !it.done) else it
        }
    }

    fun removeTask(id: Int) {
        _tasks = _tasks.filter { it.id != id }
    }

    fun filterByDone() {
        _doneTasks = !_doneTasks
    }

    fun sortByDueDate() {
        _tasks = _tasks.sortedBy { it.dueDate }
    }
}