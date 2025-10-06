package org.example.businesslogic

import org.example.data.tasks

fun getTaskStatistics() = mapOf(
    "total" to tasks.size,
    "completed" to tasks.count { it.isCompleted },
    "active" to tasks.count { !it.isCompleted },
    "completionRate" to if (tasks.isEmpty()) 0.0 else (tasks.count { it.isCompleted }.toDouble() / tasks.size * 100)
)

fun getPriorityDistribution() = tasks.groupingBy { it.priority }.eachCount()

fun getCategoryDistribution() = tasks.groupingBy { it.category }.eachCount()

fun getOverdueCount() = findOverdueTasks().size