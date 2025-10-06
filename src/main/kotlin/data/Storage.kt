package org.example.data

import java.time.LocalDate

val PRIORITIES = listOf("Низкий", "Средний", "Высокий", "Срочный")
val CATEGORIES = mutableSetOf("Работа", "Личное", "Учеба", "Здоровье", "Финансы")

var tasks = mutableListOf<Task>()
var nextId = 1

fun generateId(): Int = nextId++

fun getCurrentDate(): String = LocalDate.now().toString()