package day4

import Assert.Companion.assertThat

class Day4 {

    private val testInput = InputReader.readInput(4, test = true)
    private val input = InputReader.readInput(4, test = false)

    fun solve1() {
        assertThat(countValidPassphrases1(testInput)).isEqualTo(2)
        println("Test 1 passed. Calculating real input...")
        println(countValidPassphrases1(input))
    }

    private fun countValidPassphrases1(input: List<String>): Int {
        return input.count {
            it.split(" ").groupingBy { it }.eachCount().values.none { it > 1 }
        }
    }

    fun solve2() {
        assertThat(countValidPassphrases2(testInput)).isEqualTo(2)
        assertThat(countValidPassphrases2(listOf("iiii oiii ooii oooi oooo", "oiii ioii iioi iiio"))).isEqualTo(1)
        println("Test 2 passed. Calculating real input...")
        println(countValidPassphrases2(input))
    }

    private fun countValidPassphrases2(input: List<String>): Int {
        return input.count {
            it.split(" ").groupingBy {
                it.groupingBy { it }.eachCount()
            }.eachCount().values.none { it > 1 }
        }
    }
}
