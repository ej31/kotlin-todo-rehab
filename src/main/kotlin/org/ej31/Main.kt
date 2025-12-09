package org.ej31


fun main() {
    val repo = TodoRepository().apply {
        add("Kotlin 공부", "2024-12-31")
        add("운동하기")
        add("책 읽기", "2024-12-25")
        add("영화 보기")
    }

    println("=== 초기 상태 ===")
    repo.findAll().forEach { println(it.toPrettyString()) }

    println("\n=== toggle(1), toggle(3) ===")
    repo.toggle(1)
    repo.toggle(3)
    repo.findAll().forEach { println(it.toPrettyString()) }

    println("\n=== updateTitle(2, '헬스장 가기') ===")
    repo.updateTitle(2, "헬스장 가기")
    repo.findById(2)?.let { println(it.toPrettyString()) }

    println("\n=== 완료된 것만 ===")
    repo.findCompleted().forEach { println(it.toPrettyString()) }

    println("\n=== delete(4) ===")
    repo.delete(4)
    repo.findAll().forEach { println(it.toPrettyString()) }

    println("\n=== 통계 ===")
    println("완료: ${repo.countCompleted()}개")
    println("미완료: ${repo.findPending().size}개")

    println("\n=== summary (fold 활용) ===")
    println(repo.summary())
}