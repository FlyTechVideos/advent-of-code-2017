package day1

import Assert.Companion.assertThat

class Day1 {

    private val testInput = InputReader.readInput(1, test = true)[0]
    private val input = InputReader.readInput(1, test = false)[0]

    fun solve1() {
        assertThat(calculateSum1(testInput)).isEqualTo(9)
        println("Test 1 passed. Calculating real input...")
        println(calculateSum1(input))
    }

    private fun calculateSum1(input: String): Int = input.split("").drop(1).dropLast(1).map {
        it.toInt()
    }.plus(input.last().digitToInt())
        .fold(Pair(0, -1)) { acc, i ->
            if (i == acc.second) Pair(acc.first + i, i) else Pair(acc.first, i)
        }.first

    fun solve2() {
        assertThat(calculateSum2(testInput)).isEqualTo(6)
        println("Test 2 passed. Calculating real input...")
        println(calculateSum2(input))
    }

    private fun calculateSum2(input: String): Int = input.split("").drop(1).dropLast(1).map {
        it.toInt()
    }.chunked(input.length / 2).let { (first, second) ->
        first.zip(second).fold(0) { acc, (a, b) ->
            if (a == b) acc + a + b else acc
        }
    }
}
