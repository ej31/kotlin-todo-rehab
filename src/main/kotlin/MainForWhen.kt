package org.ej31


fun Int.toGrade(): String {
    return when {
        this >= 90 -> "A"
        this >= 80 -> "B"
        this >= 70 -> "C"
        else -> "F"
    }
}

fun main() {
    println(85.toGrade())
}