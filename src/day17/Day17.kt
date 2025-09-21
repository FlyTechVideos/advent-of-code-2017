package day17

import Assert.Companion.assertThat

class Day17 {

    private val testInput = InputReader.readInput(17, test = true)[0].toInt()
    private val input = InputReader.readInput(17, test = false)[0].toInt()

    fun solve1() {
        assertThat(calculateValue(testInput)).isEqualTo(638)
        println("Test 1 passed. Calculating real input...")
        println(calculateValue(input))
    }

    private fun calculateValue(input: Int): Int {
        var list = listOf(0)
        var index = 0
        repeat(2017) {
            index = (index + input) % list.size
            list = list.take(index + 1) + (it + 1) + list.drop(index + 1)
            index++
        }
        return list[index + 1]
    }

    fun solve2() {
        assertThat(simulateValue(testInput, 2017)).isEqualTo(1226)
        assertThat(simulateValue(input, 2017)).isEqualTo(932)
        println("Test 2 passed. Calculating real input...")
        println(simulateValue(input, 50_000_000))
    }

    private fun simulateValue(input: Int, rounds: Int): Int {
        var lastNumberThatWasPlacedAfterIndex0 = -1
        var index = 0
        var listSize = 1

        repeat(rounds) {
            index = (index + input) % listSize++
            if (index == 0) {
                lastNumberThatWasPlacedAfterIndex0 = it + 1
            }
            index++
        }

        return lastNumberThatWasPlacedAfterIndex0
    }
}
