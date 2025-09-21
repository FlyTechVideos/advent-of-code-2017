package day5

import Assert.Companion.assertThat

class Day5 {

    private val testInput = InputReader.readInput(5, test = true).map { it.toInt() }
    private val input = InputReader.readInput(5, test = false).map { it.toInt() }

    fun solve1() {
        assertThat(countSteps1(testInput.toMutableList())).isEqualTo(5)
        println("Test 1 passed. Calculating real input...")
        println(countSteps1(input.toMutableList()))
    }

    private fun countSteps1(input: MutableList<Int>): Int {
        var counter = 0
        var steps = 0
        while (counter < input.size) {
            counter += input[counter]++
            steps++
        }
        return steps
    }

    fun solve2() {
        assertThat(countSteps2(testInput.toMutableList())).isEqualTo(10)
        println("Test 2 passed. Calculating real input...")
        println(countSteps2(input.toMutableList()))
    }

    private fun countSteps2(input: MutableList<Int>): Int {
        var counter = 0
        var steps = 0
        while (counter < input.size) {
            val oldCounter = counter
            val oldValue = input[counter]
            counter += oldValue
            input[oldCounter] = if (oldValue >= 3) oldValue - 1 else oldValue + 1
            steps++
        }
        return steps
    }
}
