package day21

import Assert.Companion.assertThat

class Day21 {

    private val testInput = RuleContainer(InputReader.readInput(21, test = true))
    private val input = RuleContainer(InputReader.readInput(21, test = false))

    fun solve1() {
        assertThat(calculatePixels(testInput, 2)).isEqualTo(12)
        println("Test 1 passed. Calculating real input...")
        println(calculatePixels(input, 5))
    }

    private fun calculatePixels(ruleContainer: RuleContainer, iterations: Int): Int {
        val originalGrid = ".#./..#/###".split("/")
        var grid = originalGrid

        repeat(iterations) {
            val chunkSize = if (grid.size % 2 == 0) 2 else 3
            grid = grid.chunked(chunkSize).flatMap { rows ->
                val chunks = rows.map { row ->
                    row.chunked(chunkSize)
                }
                val final = if (chunkSize == 2) mutableListOf("", "", "") else mutableListOf("", "", "", "")

                (0..<chunks[0].size).forEach { i ->
                    val extractedSegment = chunks.map { it[i] }
                    val replacedSegment = ruleContainer.replace(extractedSegment)

                    replacedSegment.forEachIndexed { index, s -> final[index] += s }
                }

                final
            }
        }

        return grid.sumOf { it.count { c -> c == '#' } }
    }

    fun solve2() {
        println(calculatePixels(input, 18))
    }

    class Rule(fromRaw: String, toRaw: String) {
        val from = fromRaw.split("/")
        val to = toRaw.split("/")

        val isEven = from[0].length % 2 == 0
    }
    class RuleContainer(rules: List<String>) {
        private val evenRules: List<Rule>
        private val oddRules: List<Rule>

        init {
            val convertedRules = rules.map { it.split(" => ") }
                .map { Rule(it[0], it[1]) }
            evenRules = convertedRules.filter { it.isEven }
            oddRules = convertedRules.filter { !it.isEven }
        }

        fun replace(original: List<String>): List<String> {
            val rotations = listOf(
                original,
                original.rotate90(),
                original.rotate90().rotate90(),
                original.rotate90().rotate90().rotate90(),
                original.flip(),
                original.flip().rotate90(),
                original.flip().rotate90().rotate90(),
                original.flip().rotate90().rotate90().rotate90(),
            )

            val translation = if (original.size % 2 == 0) {
                evenRules.firstOrNull { it.from in rotations }?.to
            } else {
                oddRules.firstOrNull { it.from in rotations }?.to
            }

            return translation!!
        }
    }
}

private fun List<String>.rotate90(): List<String> {
    val size = this.size
    val result = MutableList(size) { "" }
    for (i in 0 until size) {
        for (j in size - 1 downTo 0) {
            result[i] += this[j][i]
        }
    }
    return result
}

private fun List<String>.flip(): List<String> {
    return this.map { it.reversed() }
}