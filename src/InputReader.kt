import java.lang.IllegalArgumentException

object InputReader {

    fun readInput(day: Int, test: Boolean = false, split: Boolean = true): List<String> {
        if (day !in 1..25) {
            throw IllegalArgumentException("AdventOfCode only has 25 days.")
        }

        val resource = this.javaClass.getResource("/inputs/day$day${if (test) "_test" else ""}.txt")
            ?: throw IllegalArgumentException("File for day $day not found: day$day${if (test) "_test" else ""}.txt")

        return if (split) resource.readText().lines().filter { it.isNotBlank() } else listOf(resource.readText())
    }
}