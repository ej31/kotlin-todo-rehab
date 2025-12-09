package org.ej31


class TodoRepository {
    private val todos = mutableListOf<Todo>()
    private var nextId = 1

    // ===== CREATE =====
    fun add(title: String, deadline: String? = null): Todo {
        val todo = Todo(
            id = nextId++,
            title = title,
            deadline = deadline
        )
        todos.add(todo)
        return todo
    }

    // ===== READ =====
    fun findAll(): List<Todo> = todos.toList()

    fun findById(id: Int): Todo? = todos.find { it.id == id }

    fun findCompleted(): List<Todo> = todos.filter { it.isCompleted }

    fun findPending(): List<Todo> = todos.filter { !it.isCompleted }

    // ===== UPDATE =====
    fun toggle(id: Int): Todo? {
        return findById(id)?.apply {
            isCompleted = !isCompleted
        }
    }

    fun updateTitle(id: Int, newTitle: String): Todo? {
        return findById(id)?.let { todo ->
            val index = todos.indexOf(todo)
            val updated = todo.copy(title = newTitle)
            todos[index] = updated
            updated
        }
    }

    // ===== DELETE =====
    fun delete(id: Int): Boolean {
        return findById(id)?.let { todos.remove(it) } ?: false
    }

    fun deleteCompleted(): Int {
        val completed = findCompleted()
        todos.removeAll(completed)
        return completed.size
    }

    // ===== 통계 (fold 활용) =====
    fun countCompleted(): Int =
        todos.fold(0) { acc, todo ->
            if (todo.isCompleted) acc + 1 else acc
        }

    // 더 간단한 방법도 있음: todos.count { it.isCompleted }
    fun summary(): String {
        return todos.fold("📋 TODO 목록:\n") { acc, todo ->
            val status = if (todo.isCompleted) "✅" else "⬜"
            acc + "$status [${todo.id}] ${todo.title}\n"
        }
    }
}

// ===== 확장 함수 =====
fun Todo.toPrettyString(): String {
    val status = if (isCompleted) "✅" else "⬜"
    val deadlineText = deadline?.let { " | 📅 $it" } ?: ""
    return "$status [${id}] $title$deadlineText"
}
