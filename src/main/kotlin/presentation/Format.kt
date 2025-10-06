package org.example.presentation

import org.example.data.Task
import java.time.LocalDate
import java.time.format.DateTimeFormatter

fun formatPriorityWithEmoji(priority: String): String = when (priority) {
    "Низкий" -> "🔵 Низкий"
    "Средний" -> "🟡 Средний"
    "Высокий" -> "🟠 Высокий"
    "Срочный" -> "🔴 Срочный"
    else -> "⚪ $priority"
}

fun printTask(task: Task, index: Int) {
    val statusEmoji = if (task.isCompleted) "✅" else "❌"
    val overdue = if (!task.isCompleted && isDueDateOverdue(task.dueDate)) " ⚠️" else ""

    println("""
        === СПИСОК ЗАДАЧ (${index + 1}) ===
        ${index + 1}. $statusEmoji [${task.id}] ${task.title}$overdue
           📄 ${task.description ?: "Без описания"}
           🗂 Категория: ${task.category}
           📅 Создана: ${task.createdAt} | Выполнить до: ${task.dueDate}
           🔖 Приоритет: ${formatPriorityWithEmoji(task.priority)}
        """.trimIndent())
}

fun isDueDateOverdue(dueDateStr: String): Boolean {
    return try {
        val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")
        val dueDate = LocalDate.parse(dueDateStr, formatter)
        val today = LocalDate.now()
        dueDate.isBefore(today)
    } catch (e: Exception) {
        false
    }
}

fun printTasks(tasks: List<Task>) {
    if (tasks.isEmpty()) {
        println("📋 Список задач пуст")
        return
    }
    tasks.forEachIndexed { i, task ->
        printTask(task, i)
        println("-".repeat(50))
    }
}