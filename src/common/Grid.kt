package common

class Grid<T> (
    private val gridMap: Array<Array<T>>
) {

    fun get(location: Location): T =
        gridMap[location.y][location.x]

    fun get(x: Int, y: Int) =
        gridMap[y][x]

    fun getLocationOf(cell: T): Location {
        gridMap.forEachIndexed { yIndex, line ->
            line.forEachIndexed { xIndex, currentCell ->
                    if (currentCell == cell) {
                        return Location(xIndex, yIndex)
                    }
                }
            }

        throw IllegalArgumentException("Grid does not have a start (S) position.")
    }

    /**
     * (0..Width)
     */
    fun getIndicesX(yIndex: Int = 0): IntRange =
        gridMap[yIndex].indices

    /**
     * (0..Height)
     */
    fun getIndicesY(): IntRange =
        gridMap.indices

    /**
     * Width
     */
    fun getSizeX(yIndex: Int = 0): Int =
        gridMap[yIndex].size

    /**
     * Height
     */
    fun getSizeY(): Int =
        gridMap.size

    fun isOutOfBounds(location: Location): Boolean =
        isOutOfBounds(location.x, location.y)

    fun isOutOfBounds(x: Int, y: Int): Boolean =
        (y < 0) || (y >= getSizeY()) ||
        (x < 0) || (x >= getSizeX(y))

    override fun toString(): String =
        gridMap.joinToString(separator = "\n") { line ->
            line.joinToString(separator = "")
        }

    companion object {
        inline fun <reified T> List<String>.toGrid(charMapper: (Char) -> T = { it as T }): Grid<T> =
            map { line ->
                line.toCharArray()
                    .map { charMapper.invoke(it) }
                    .toTypedArray()
            }.toTypedArray()
                .let { Grid(it) }
    }
}

data class Location(
    val x: Int,
    val y: Int
) {

    fun moveDown(step: Int = 1): Location =
        copy(y = y + step)

    fun moveLeft(step: Int = 1): Location =
        copy(x = x - step)

    fun moveRight(step: Int = 1): Location =
        copy(x = x + step)

    fun moveUp(step: Int = 1): Location =
        copy(y = y - step)

    override fun toString(): String =
        "$x:$y"

}
