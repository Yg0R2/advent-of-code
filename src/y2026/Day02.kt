package y2026

import DayX
import extension.repeat

class Day02 : DayX<Int>(
    listOf(16, 11, 30, 35),
    listOf(32, 33,55, 103),
) {

    private val waypoints = listOf(
        'r', // red
        'o', // orange
        'y', // yellow
        'g', // green
        'b', // blue
        'v', // violet
    )

    override fun part1(input: List<String>): Int {
        val program = input.validate().first()

        return calculateDistance(program)
    }

    override fun part2(input: List<String>): Int {
        val program = input.validate().last()

        return calculateDistance(rearrangeProgram(program))
    }

    private fun calculateDistance(program: String): Int {
        var currentWaypointIndex = 0

        return program.map { programStep ->
            val nextWaypointIndex = waypoints.indexOf(programStep)

            val distance = if (currentWaypointIndex == nextWaypointIndex) {
                waypoints.size
            } else {
                // (1 - 5 + 6) % 6 = 2
                // (2 - 5 + 6) % 6 = 3
                // (5 - 1 + 6) % 6 = 4
                // (5 - 2 + 6) % 6 = 3
                (nextWaypointIndex - currentWaypointIndex + waypoints.size) % waypoints.size
            }

            currentWaypointIndex = nextWaypointIndex

            distance
        }.sum()
    }

    /**
     * Rearranges the program to maximize the distance between waypoints.
     * The first waypoint is fixed, so it is moved to the front, and the remaining waypoints are arranged in reverse order to keep the maximum distance between them.
     */
    private fun rearrangeProgram(program: String): String {
        val groupedProgram = program.groupingBy { it }
            .eachCount()

        return (waypoints.drop(1) + waypoints.first())
            .reversed()
            .mapNotNull { it.repeat(groupedProgram[it]) }
            .joinToString("")
    }

    companion object {
        private fun <T: Any> Collection<T>.validate(): Collection<T> =
            also {
                require(it.size in (1..2)) {
                    "Expected maximum 2 line of input, but got ${it.size} lines."
                }
            }
    }

}
