package org.ej31


data class Person(val name: String, val todo: Todo?)

data class Todo(
    val title: String, val deadline: String?, val isCompleted: Boolean = false
)

fun main() {
    val person = Person ("철수", null)
    println(person.todo?.deadline?.length ?: 0)
    val todos = mutableListOf<Todo>(
        Todo("할일 1", null),
        Todo("할일 2", null),
        Todo("할일 3", "내일"),
        Todo("할일 4", "모레", true),
    )
    for (todo in todos) {
        println("${todo.title}, ${todo.deadline},${todo.deadline?.length ?: "마감일 없음"} ${todo.isCompleted}")
        print(todo.deadline?.length ?: 0)
        // safe call, elvis operand
    }
}