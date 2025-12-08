package org.ej31

class Todo(
    val title: String,
    val isCompleted: Boolean = false
)

fun main() {
    val todo = Todo("Kotlin 공부하기")
    println(todo.isCompleted)

    val todos = mutableListOf<Todo>()
    todos.add(Todo("하나!", false))
    todos.add(Todo("둘!", true))
    todos.add(Todo("셋!", true))

    todos.add(Todo("야!!", false))
    todos.forEach { println("${it.title}, ${it.isCompleted}") }
}