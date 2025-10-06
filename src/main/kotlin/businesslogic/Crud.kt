package org.example.businesslogic

import org.example.data.*
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import kotlin.random.Random

fun createTask(
    title: String,
    description: String?,
    priority: String,
    dueDate: String,
    category: String
) {
    val newTask = Task(
        id = generateId(),
        title = title,
        description = description,
        priority = priority,
        dueDate = dueDate,
        isCompleted = false,
        category = category,
        createdAt = getCurrentDate()
    )
    tasks.add(newTask)
}

fun findTaskById(id: Int): Task? = tasks.find { it.id == id }

fun updateTask(
    id: Int,
    title: String,
    description: String?,
    priority: String,
    dueDate: String,
    category: String
): Boolean {
    val task = findTaskById(id) ?: return false
    if (task.isCompleted) return false

    task.title = title
    task.description = description
    task.priority = priority
    task.dueDate = dueDate
    task.category = category

    return true
}

fun deleteTask(id: Int): Boolean {
    val task = findTaskById(id) ?: return false
    return tasks.remove(task)
}

fun markTaskAsCompleted(id: Int): Boolean {
    val task = findTaskById(id) ?: return false
    if (task.isCompleted) return false
    task.isCompleted = true
    return true
}

fun generateSampleTasks() {
    val titles = listOf(
        "Подготовить презентацию",
        "Купить продукты",
        "Пройти курс по Kotlin",
        "Записаться на тренировку",
        "Оплатить счета"
    )
    val descriptions = listOf(
        "По проекту Q4",
        "Молоко, хлеб, яйца",
        "Сделать практическую работу",
        "В спортзале в 18:00",
        "Коммунальные услуги"
    )

    repeat(5) {
        val title = titles[Random.nextInt(titles.size)]
        val desc = descriptions[Random.nextInt(descriptions.size)]
        val priority = PRIORITIES[Random.nextInt(PRIORITIES.size)]
        val category = CATEGORIES.random()
        val dueDate = generateRandomDate()

        createTask(title, desc, priority, dueDate, category)
    }
    println("✨ Сгенерировано 5 примеров задач.")
}

private fun generateRandomDate(): String {
    val today = LocalDate.now()
    val future = today.plusDays(Random.nextLong(30))
    return future.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))
}