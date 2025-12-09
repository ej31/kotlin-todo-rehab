package org.ej31


data class TodoV2(
    val id: Int,
    val title: String,
    val deadline: String?,
    var isCompleted: Boolean = false
)

fun TodoV2.formattedDeadLine(): String =
    deadline?.let { "\uD83D\uDCC5 $it" } ?: "\uD83D\uDCC5 없음"

fun TodoV2.toPrettyString(): String {
    val status = if (isCompleted) "✅" else "☑\uFE0F"
    return "$status [${id}] $title | ${formattedDeadLine()}"
}

// 리스트 확장 함수: 완료 된 것만
fun List<TodoV2>.completed(): List<TodoV2> =
    filter { it.isCompleted }


// 리스트 확장 함수 : 미완료만
fun List<TodoV2>.uncompleted(): List<TodoV2> =
    filter { !it.isCompleted }

fun getCompletedTitles(todos: List<Todo>): List<String> {
    // filter + map
    todos
        .filter { it.isCompleted}
        .map { it.title}

    val result = mutableListOf<String>()
    for (todo in todos) {
        if (todo.isCompleted) {
            result.add(todo.title)
        }
    }
    return result
}

// 제목만 추출
fun List<TodoV2>.extractTitle(): List<String> =
    map { it.title }

fun main() {
    val todos = listOf(
        TodoV2(1, "Kotlin 공부", "2024-12-31"),
        TodoV2(2, "운동하기", null, isCompleted = true),
        TodoV2(3, "책 읽기", "2024-12-25"),
        TodoV2(4, "영화 보기", null, isCompleted = true)
    )

    // 전체 목록
    todos.forEach { println(it.toPrettyString()) }
    println("---")
    // 미완료
    todos.uncompleted().forEach { println(it.toPrettyString()) }
    println("---")

    // 완료된 할일 제목
    todos.completed().forEach { println(it.toPrettyString()) }
    println("---")

    // 마감일 있는 것만
    todos
        .filter { it.deadline != null }
        .map { "${it.title}: ${it.deadline}" }
        .forEach { println(it) }
}