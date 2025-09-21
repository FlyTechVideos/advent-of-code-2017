package day9

import Assert.Companion.assertThat

class Day9 {

    private val testInput = InputReader.readInput(9, test = true)[0]
    private val input = InputReader.readInput(9, test = false)[0]

    fun solve1() {
        assertThat(findTotalScore(testInput).first).isEqualTo(77)
        println("Test 1 passed. Calculating real input...")
        println(findTotalScore(input).first)
    }

    private fun findTotalScore(input: String): Pair<Int, Int> {
        var i = 0
        var totalScore = 0
        var currentDepth = 0
        var nonCanceledGarbage = 0
        var inGarbage = false
        while (i < input.length) {
            if (inGarbage) {
                if (input[i] != '!' && input[i] != '>') {
                    nonCanceledGarbage++
                }
            }
            when (input[i]) {
                '{' -> if (!inGarbage) {
                    currentDepth++
                    totalScore += currentDepth
                }
                '}' -> if (!inGarbage) {
                    currentDepth--
                }
                '<' -> if (!inGarbage) {
                    inGarbage = true
                }
                '>' -> if (inGarbage) {
                    inGarbage = false
                }
                '!' -> i++
            }
            i++
        }
        return Pair(totalScore, nonCanceledGarbage)
    }

    fun solve2() {
        println(findTotalScore(input).second)
    }
}
