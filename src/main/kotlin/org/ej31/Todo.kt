package org.ej31

data class Todo(
    val id: Int,
    val title: String,
    val deadline: String? = null,
    var isCompleted: Boolean = false
)
