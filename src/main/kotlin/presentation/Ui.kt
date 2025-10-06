package org.example.presentation

import org.example.businesslogic.*
import org.example.data.CATEGORIES
import org.example.data.PRIORITIES
import org.example.data.getCurrentDate
import org.example.data.tasks
import java.util.*

fun showMainMenu() {
    println("\n" + "=".repeat(60))
    println("              📋 СИСТЕМА УПРАВЛЕНИЯ ЗАДАЧАМИ")
    println("=".repeat(60))
    println("0. Показать все задачи")
    println("1. Добавить задачу")
    println("2. Отметить задачу выполненной")
    println("3. Редактировать задачу")
    println("4. Удалить задачу")
    println("5. Поиск задач")
    println("6. Статистика")
    println("7. Сгенерировать примеры задач")
    println("8. Выход")
    println("-".repeat(60))
}

fun handleViewAll() {
    println("\n=== ВСЕ ЗАДАЧИ (${tasks.size}) ===")
    printTasks(findAllTasks())
}

fun handleAddTask(scanner: Scanner) {
    println("\n=== ДОБАВЛЕНИЕ НОВОЙ ЗАДАЧИ ===")

    print("Введите название задачи: ")
    val title = scanner.nextLine().trim()
    if (!isValidTitle(title)) {
        println("❗ Название не может быть пустым.")
        return
    }

    print("Введите описание (Enter — пропустить): ")
    val description = scanner.nextLine().ifBlank { null }

    println("Выберите приоритет:")
    PRIORITIES.forEachIndexed { index, p ->
        println("${index + 1}. $p")
    }
    print("Ваш выбор (1-4): ")
    val prioChoice = safeNextInt(scanner) ?: return
    val priority = if (prioChoice in 1..4) PRIORITIES[prioChoice - 1] else "Средний"

    println("Доступные категории:")
    CATEGORIES.forEachIndexed { index, c ->
        println("${index + 1}. $c")
    }
    println("6. Создать новую категорию")
    print("Ваш выбор: ")
    val catChoice = safeNextInt(scanner) ?: return
    val category = when (catChoice) {
        6 -> {
            print("Введите новую категорию: ")
            val newCat = scanner.nextLine().trim()
            addNewCategory(newCat)
            newCat
        }
        in 1..CATEGORIES.size -> CATEGORIES.elementAt(catChoice - 1)
        else -> "Личное"
    }

    print("Введите дату выполнения (дд.мм.гггг или Enter для сегодня): ")
    val dueDateInput = scanner.nextLine().trim()
    val dueDate = if (dueDateInput.isBlank()) {
        getCurrentDate()
    } else {
        if (isValidDate(dueDateInput)) dueDateInput else {
            println("❗ Некорректный формат даты. Используется сегодня.")
            getCurrentDate()
        }
    }

    createTask(title, description, priority, dueDate, category)
    println("✅ Задача '${title}' добавлена с ID: ${tasks.last().id}")
}

fun handleMarkCompleted(scanner: Scanner) {
    print("\n✅ Введите ID задачи для отметки как выполненной: ")
    val id = safeNextInt(scanner) ?: return
    if (markTaskAsCompleted(id)) {
        println("✅ Задача №$id отмечена как выполненная.")
    } else {
        println("❌ Задача не найдена или уже выполнена.")
    }
}

fun handleEditTask(scanner: Scanner) {
    print("\n✏️ Введите ID задачи для редактирования: ")
    val id = safeNextInt(scanner) ?: return
    val task = findTaskById(id)
    if (task == null) {
        println("❌ Задача не найдена.")
        return
    }
    if (task.isCompleted) {
        println("🔒 Нельзя редактировать выполненную задачу.")
        return
    }

    println("Редактирование задачи: '${task.title}'")
    print("Новое название (Enter — оставить текущее): ")
    val newTitle = scanner.nextLine().trim().ifBlank { task.title }

    print("Новое описание (Enter — оставить текущее): ")
    val newDescription = scanner.nextLine().ifBlank { task.description }

    println("Приоритет [1.Низкий 2.Средний 3.Высокий 4.Срочный] (Enter — оставить текущий): ")
    val prioInput = scanner.nextLine().trim()
    val newPriority = when (prioInput) {
        "1" -> "Низкий"
        "2" -> "Средний"
        "3" -> "Высокий"
        "4" -> "Срочный"
        "" -> task.priority
        else -> if (isValidPriority(prioInput)) prioInput else task.priority.also {
            println("❗ Неверный приоритет. Оставлен прежний.")
        }
    }

    print("Новая дата (dd.MM.yyyy, Enter — оставить текущую): ")
    val newDueDate = scanner.nextLine().trim().ifBlank { task.dueDate }
    if (newDueDate != task.dueDate && !isValidDate(newDueDate)) {
        println("❗ Некорректный формат даты.")
        return
    }

    println("Категории: ${CATEGORIES.joinToString(", ")}")
    print("Новая категория (или Enter — оставить текущую): ")
    val newCategory = scanner.nextLine().trim().ifBlank { task.category }
    if (newCategory != task.category) addNewCategory(newCategory)

    updateTask(id, newTitle, newDescription, newPriority, newDueDate, newCategory)
    println("✅ Задача №$id успешно обновлена.")
}

fun handleDeleteTask(scanner: Scanner) {
    print("\n❌ Введите ID задачи для удаления: ")
    val id = safeNextInt(scanner) ?: return
    val task = findTaskById(id)
    if (task == null) {
        println("❌ Задача не найдена.")
        return
    }

    println("Вы уверены, что хотите удалить задачу: '${task.title}'? (да/нет)")
    if (scanner.nextLine().trim().lowercase() in listOf("да", "yes", "y")) {
        if (deleteTask(id)) {
            println("🗑 Задача №$id успешно удалена.")
        } else {
            println("❌ Не удалось удалить задачу.")
        }
    } else {
        println("Операция отменена.")
    }
}

fun handleSearch(scanner: Scanner) {
    print("\n🔍 Введите текст для поиска: ")
    val query = scanner.nextLine().trim()
    if (query.isEmpty()) {
        println("❗ Запрос пустой.")
        return
    }
    val results = searchTasksByQuery(query)
    println("\nРЕЗУЛЬТАТЫ ПОИСКА ПО ЗАПРОСУ: '$query'")
    printTasks(results)
}

fun handleAnalytics() {
    println("\n=== СТАТИСТИКА ===")
    val stats = getTaskStatistics()

    println("Общее количество задач: ${stats["total"]}")
    println("Выполненных: ${stats["completed"]}")
    println("Активных: ${stats["active"]}")
    println("Процент выполнения: ${String.format("%.1f%%", stats["completionRate"])}")

    println("\n📈 Распределение по приоритетам:")
    getPriorityDistribution().forEach { (p, c) ->
        println("  ${formatPriorityWithEmoji(p)}: $c")
    }

    println("\n📁 Распределение по категориям:")
    getCategoryDistribution().forEach { (c, count) -> println("  $c: $count") }

    println("\n⏰ Просрочено: ${getOverdueCount()} задач(и)")
}

fun safeNextInt(scanner: Scanner): Int? {
    return try {
        scanner.nextLine().trim().toInt()
    } catch (e: NumberFormatException) {
        println("❗ Ожидалось число.")
        null
    }
}





