package org.ej31

data class Todo(
    val title: String,
    val deadline: String?,
    val isCompleted: Boolean = false
)

fun Todo.statusEmoji(): String {
    return when (isCompleted) {
        true -> "✅"
        false -> "⬜"
    }
}

fun Todo.toPrettyString(): String {
    return "${statusEmoji()}\t${title}\t|\t${deadlineStatus()}"
}

// 걍 글자수로 판단 -> 이후에 kotlinx Clock 으로 시간계산 해보자
fun Todo.deadlineStatus(): String {
    return when {
        deadline == null -> "\uD83C\uDF1F 마감일 없음"
        deadline.length <= 8 -> "\uD83D\uDD25 마감 임박"
        else -> "여유 있는 상태"
    }
}

fun main() {
    val todos = mutableListOf(
        Todo("Kotlin 공부", "12-31"),
        Todo("f45 갔다오기", "매일"),
        Todo("Kotlin 공부", "12-31"),
    )

    for (todo in todos) {
        println(todo.toPrettyString())
    }

}