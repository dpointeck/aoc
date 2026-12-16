package aoc

fun readInput(name: String): String =
    object {}.javaClass.getResource("/$name")?.readText()
        ?: error("Missing src/main/resources/$name; save your puzzle input there.")
