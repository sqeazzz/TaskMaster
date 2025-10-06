package org.example

import org.example.businesslogic.generateSampleTasks
import org.example.presentation.*

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val scanner = java.util.Scanner(System.`in`)
    var running = true

    println("🚀 Добро пожаловать в TaskMaster!")

    while (running) {
        showMainMenu()
        print("Выберите действие (0-8): ")
        when (val choice = scanner.nextLine().trim()) {
            "0" -> handleViewAll()
            "1" -> handleAddTask(scanner)
            "2" -> handleMarkCompleted(scanner)
            "3" -> handleEditTask(scanner)
            "4" -> handleDeleteTask(scanner)
            "5" -> handleSearch(scanner)
            "6" -> handleAnalytics()
            "7" -> generateSampleTasks()
            "8" -> {
                println("👋 До свидания!")
                running = false
            }
            else -> println("❗ Неверный выбор. Пожалуйста, введите число от 0 до 8.")
        }
        println("\nНажмите Enter, чтобы продолжить...")
        scanner.nextLine()
    }
    scanner.close()
}