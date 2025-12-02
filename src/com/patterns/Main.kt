package com.patterns
import java.io.PrintStream
import java.nio.charset.StandardCharsets

fun main() {
    // Установка UTF-8 для вывода
    System.setOut(PrintStream(System.out, true, StandardCharsets.UTF_8.name()))
    println("=== Запуск примеров всех паттернов проектирования ===\n")

    // Порождающие паттерны
    println("\n=== ПОРОЖДАЮЩИЕ ПАТТЕРНЫ ===\n")
    runCreationalPatterns()

    // Структурные паттерны
    println("\n=== СТРУКТУРНЫЕ ПАТТЕРНЫ ===\n")
    runStructuralPatterns()

    // Поведенческие паттерны
    println("\n=== ПОВЕДЕНЧЕСКИЕ ПАТТЕРНЫ ===\n")
    runBehavioralPatterns()

    println("\n=== Все примеры успешно выполнены ===")
}