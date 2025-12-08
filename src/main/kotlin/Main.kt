package org.ej31

fun main() {
    val todos = mutableListOf<String>()
    todos.add("코틀린 재활치료 중,,,,")
    todos.add("공부하기 1")

    todos.forEach { println(it) }
}