import extension.green
import extension.lightGray
import extension.yellow
import utils.Logger
import java.io.File
import java.io.FileNotFoundException
import java.time.LocalDate

abstract class DayX<T>(
    private val testPart1ExpectedResults: List<T>,
    private val testPart2ExpectedResults: List<T>,
    private val part1InvalidResults: List<T> = emptyList(),
    private val part2InvalidResults: List<T> = emptyList()
) {

    constructor(
        testPart1ExpectedResult: T,
        testPart2ExpectedResult: T,
        part1InvalidResult: T? = null,
        part2InvalidResult: T? = null
    ) : this(
        listOf(testPart1ExpectedResult),
        listOf(testPart2ExpectedResult),
        listOfNotNull(part1InvalidResult),
        listOfNotNull(part2InvalidResult)
    )


    protected abstract fun part1(input: List<String>): T

    protected abstract fun part2(input: List<String>): T

    private fun readInput(
        partName: String,
        fileNameInfix: String = "",
    ): List<String> {
        val fileNamePrefix = javaClass.name.replace(".", "/")

        val inputFile = File("src", "$fileNamePrefix${fileNameInfix}_$partName.txt").takeIf { it.exists() }
            ?: File("src", "$fileNamePrefix$fileNameInfix.txt").takeIf { it.exists() }
            ?: throw FileNotFoundException(
                "Input file not found for $fileNamePrefix${fileNameInfix}_$partName.txt or $fileNamePrefix$fileNameInfix.txt"
            )

        return inputFile.readLines()
    }

    private fun run() {
        // --------------------------
        // Run with TEST data
        // --------------------------
        println("Running part1 with TEST data...".yellow())
        verifyTestResults("part1", this::part1, testPart1ExpectedResults)

        println("Running part2 with TEST data...".yellow())
        verifyTestResults("part2", this::part2, testPart2ExpectedResults)

        // --------------------------
        // Run with REAL data
        // --------------------------
        println("Running part1 with REAL data...".yellow())
        verifyResult("part1", this::part1, part1InvalidResults)

        println("Running part2 with REAL data...".yellow())
        verifyResult("part2", this::part2, part2InvalidResults)
    }

    private fun verifyResult(
        partName: String,
        actualProvider: (List<String>) -> T,
        invalidResults: List<T>,
    ) {
        val actual = actualProvider(readInput(partName))

        println("Checking ($partName input) result: `$actual`".lightGray())

        invalidResults.forEach { invalid ->
            println("- against invalid result: `$invalid`".lightGray())

            require(actual != invalid) {
                """

                    Invalid: `$invalid`
                    Actual : `$actual`
                """.trimIndent()
            }
        }

        println("Test passed!".green())
        println()
    }

    private fun verifyTestResults(
        partName: String,
        actualProvider: (List<String>) -> T,
        expectedResults: List<T>,
    ) {
        expectedResults.forEachIndexed { index, expected ->
            val actual = actualProvider(readInput(partName, "_test${index.toTestIndexSuffix()}"))

            println("Checking ($partName input) result: `$actual`".lightGray())

            require(actual == expected) {
                """

                Expected: `$expected`
                Actual  : `$actual`
            """.trimIndent()
            }

            println("Test passed!".green())
            println()
        }
    }

    companion object {
        fun runTest(year: Int = LocalDate.now().year, day: Int, vararg args: String) {
            val className = "y$year.Day${day.toString().padStart(2, '0')}"
            val dayX: DayX<*> = Class.forName(className)
                .constructors[0]
                .newInstance()
                .let { it as DayX<*> }

            if (args.isNotEmpty()) {
                Logger.isDebugEnabled = args.contains("--debug")
            }

            dayX.run()
        }

        private fun Int.toTestIndexSuffix(): String =
            if (this == 0) {
                ""
            } else {
                "${this + 1}"
            }
    }

}
