package day13

import Assert.Companion.assertThat

class Day13 {

    private val testInput = InputReader.readInput(13, test = true).map {
        val split = it.split(": ")
        split[0].toInt() to split[1].toInt()
    }
    private val input = InputReader.readInput(13, test = false).map {
        val split = it.split(": ")
        split[0].toInt() to split[1].toInt()
    }

    fun solve1() {
        assertThat(calculateSeverity(testInput)).isEqualTo(24)
        println("Test 1 passed. Calculating real input...")
        println(calculateSeverity(input))
    }

    private fun calculateSeverity(input: List<Pair<Int, Int>>): Int {
        return input.filter { (depth, range) ->
            depth % ((range - 1) * 2) == 0
        }.sumOf { (depth, range) -> depth * range }
    }

    fun solve2() {
        assertThat(calculatePainlessPassing(testInput)).isEqualTo(10)
        println("Test 2 passed. Calculating real input...")
        println(calculatePainlessPassing(input))
    }

    private fun calculatePainlessPassing(input: List<Pair<Int, Int>>): Int {
        return (0..2_147_483_647).find { i ->
            input.none { (depth, range) ->
                (depth + i) % ((range - 1) * 2) == 0
            }
        }!!
    }
}
