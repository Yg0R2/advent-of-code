package y2026

import DayX

class Day01 : DayX<Int>(
    186276,
    193050,
) {

    override fun part1(input: List<String>): Int =
        solve(input) {
            sortedByDescending { it.value }
        }

    override fun part2(input: List<String>): Int =
        solve(input) {
            sortedBy { it.value }
        }

    private fun solve(
        input: List<String>,
        sortOperation: Collection<Map.Entry<Int, Int>>.() -> Collection<Map.Entry<Int, Int>>,
    ): Int =
        input.map { it.toInt() }
            // This is a bit faster...
            .groupingBy { it }
            .eachCount()
            // ... than this.
//            .groupBy { it }
//            .mapValues { it.value.size }
            .entries
            .sortOperation()
            .map { it.key }
            .take(3)
            .fold(1, Math::multiplyExact)

}
