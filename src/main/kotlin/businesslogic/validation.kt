package org.example.businesslogic


import org.example.data.CATEGORIES
import org.example.data.PRIORITIES
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

fun isValidTitle(title: String): Boolean = title.trim().isNotEmpty()

fun isValidPriority(priority: String): Boolean = PRIORITIES.contains(priority)

fun isValidCategory(category: String): Boolean = category.isNotBlank()

fun parseDate(dateStr: String): LocalDate? {
    return try {
        DateTimeFormatter.ofPattern("dd.MM.yyyy").parse(dateStr) as LocalDate
    } catch (e: DateTimeParseException) {
        null
    }
}

fun isValidDate(dateStr: String): Boolean = parseDate(dateStr) != null

fun addNewCategory(category: String) {
    if (category.isNotBlank() && !CATEGORIES.contains(category)) {
        CATEGORIES.add(category)
    }
}