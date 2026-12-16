package day01

import aoc.readInput

fun parseInput(input: String): List<Long> = input.lines().filter { it.isNotBlank() }.map { it.toLong() }

private fun productOfTop3(numbers: List<Long>, byCount: Comparator<Map.Entry<Long, Int>>): Long =
    numbers.groupingBy { it }.eachCount().entries
        .sortedWith(byCount)
        .take(3)
        .fold(1L) { product, entry -> product * entry.key }

fun part1(numbers: List<Long>): Long = productOfTop3(numbers, compareByDescending { it.value })

fun part2(numbers: List<Long>): Long = productOfTop3(numbers, compareBy { it.value })

fun main() {
    val numbers = parseInput(readInput("day01.txt"))
    println(part1(numbers))
    println(part2(numbers))
}
