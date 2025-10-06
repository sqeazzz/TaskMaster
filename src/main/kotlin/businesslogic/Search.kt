package org.example.businesslogic


import org.example.data.Task
import org.example.data.tasks
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

fun findAllTasks() = tasks.toList()

fun findActiveTasks() = tasks.filter { !it.isCompleted }

fun findCompletedTasks() = tasks.filter { it.isCompleted }

fun searchTasksByQuery(query: String): List<Task> {
    val lowerQuery = query.lowercase()
    return tasks.filter {
        it.title.lowercase().contains(lowerQuery) ||
                (it.description?.lowercase()?.contains(lowerQuery) ?: false)
    }
}

fun filterTasksByCategory(category: String): List<Task> =
    tasks.filter { it.category == category }

fun filterTasksByPriority(priority: String): List<Task> =
    tasks.filter { it.priority == priority }

fun findOverdueTasks(): List<Task> {
    val today = LocalDate.now()
    return tasks.filter { !it.isCompleted && isDateBefore(it.dueDate, today) }
}

private fun isDateBefore(dueDateStr: String, date: LocalDate): Boolean {
    return try {
        val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")
        val dueDate = LocalDate.parse(dueDateStr, formatter)
        dueDate.isBefore(date)
    } catch (e: DateTimeParseException) {
        false
    }
}