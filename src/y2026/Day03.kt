package y2026

import DayX
import common.Grid
import common.Grid.Companion.toGrid
import common.Location

class Day03 : DayX<Int>(
    listOf(1, 2, 5, 30),
    listOf(1, 6, 5, 196),
) {

    override fun part1(input: List<String>): Int =
        runAndValidate(input) { grid ->
            var foundSquares: Int? = null

            for (y1 in grid.getIndicesY()) {
                for (x1 in grid.getIndicesX(y1)) {
                    // Top-left corner
                    if (grid.get(y1, x1) != TREE) {
                        continue
                    }

                    for (delta in (1..maxOf(grid.getSizeY(), grid.getSizeX()))) {
                        // Bottom-right corner
                        val y2 = y1 + delta
                        val x2 = x1 + delta

                        if (grid.isOutOfBounds(x2, y2)) {
                            break
                        }

                        if (
                            (grid.get(y1, x2) != TREE) ||
                            (grid.get(y2, x1) != TREE) ||
                            (grid.get(y2, x2) != TREE)
                        ) {
                            continue
                        }

                        foundSquares = foundSquares?.plus(1) ?: 1
                    }
                }
            }

            foundSquares
        }

    /**
     * .#... (1:0) v1
     * ....# (4:1) v2
     * .....
     * #.... (0:3) v4
     * ...#. (3:4) v3
     */
    override fun part2(input: List<String>): Int =
        runAndValidate(input) { grid ->
            var foundSquares: Int? = null

            for (y1 in grid.getIndicesY()) {
                for (x1 in grid.getIndicesX(y1)) {
                    val vertex1 = Location(x1, y1)

                    if (grid.get(vertex1) != TREE) {
                        continue
                    }

                    for (y2 in grid.getIndicesY()) {
                        for (x2 in grid.getIndicesX(y2)) {
                            val vertex2 = Location(x2, y2)

                            if (vertex1 == vertex2) {
                                continue
                            }

                            if (grid.get(vertex2) != TREE) {
                                continue
                            }

                            val deltaX = vertex2.x - vertex1.x // v2(4:1) - v1(1:0) => 4-1 = 3
                            val deltaY = vertex2.y - vertex1.y // v2(4:1) - v1(1:0) => 1-0 = 1

                            // v2(4-dY:1+dX) => (4-1:1+3) => (3:4)
                            val vertex3 = Location(vertex2.x - deltaY, vertex2.y + deltaX)
                            if (grid.isOutOfBounds(vertex3)) {
                                continue
                            } else if (grid.get(vertex3) != TREE) {
                                continue
                            }

                            // v3(3-dX:4-dY) => (3-3:4-1) => (0:3)
                            // v1(1-dY:0+dX) => (1-1:0+3) => (0:3)
                            val vertex4 = Location(vertex3.x - deltaX, vertex3.y - deltaY)
                            if (grid.isOutOfBounds(vertex4)) {
                                continue
                            } else if (grid.get(vertex4) != TREE) {
                                continue
                            }

                            foundSquares = foundSquares?.plus(1) ?: 1
                        }
                    }
                }
            }

            foundSquares?.div(4) // Each square is found 4 times (4 vertices)
        }

    private fun runAndValidate(
        input: List<String>,
        runCall: (Grid<Char>) -> Int?,
    ): Int {
        val grids = convertToGrids(input)

        return grids.mapNotNull(runCall)
            .also {
                require(it.size == grids.size) {
                    "Expected to find a single result for each grid, but found ${it.size} results for ${grids.size} grids."
                }
            }.distinct()
            .also {
                require(it.size == 1) {
                    "Expected to find a single result for all grids, but found ${it.size} distinct results: $it"
                }
            }.single()
    }

    companion object {
        private const val TREE = '#'
        private const val GROUND = '.'

        private fun convertToGrids(input: List<String>): List<Grid<Char>> {
            val maps = mutableListOf<List<String>>()

            var map = mutableListOf<String>()
            for (i in input.indices) {
                val line = input[i]

                if (line.isNotBlank()) {
                    map.add(line)
                }

                if (line.isBlank() || (i == input.lastIndex)) {
                    maps.add(map)

                    map = mutableListOf()
                }
            }

            return maps.map { it.toGrid() }
        }
    }

}
