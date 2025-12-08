package org.ej31


class Todo(
    val title: String
)

fun main() {
    val todos = mutableListOf<Todo>()
    todos.add(Todo("데이터 감싸기.. 음음.."))
    todos.add(Todo("어우... 파이썬 마렵네"))

    for (todo in todos) {
        println(todo.title)
    }
}