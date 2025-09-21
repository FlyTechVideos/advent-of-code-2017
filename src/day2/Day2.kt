package day2

import Assert.Companion.assertThat

class Day2 {

    private val testInput = InputReader.readInput(2, test = true)
    private val input = InputReader.readInput(2, test = false)

    fun solve1() {
        assertThat(calculateChecksum(testInput)).isEqualTo(18)
        println("Test 1 passed. Calculating real input...")
        println(calculateChecksum(input))
    }

    private fun calculateChecksum(input: List<String>): Int {
        return input.sumOf {
            it.split("\\s+".toRegex()).map { num -> num.toInt() }.let { nums ->
                nums.maxOrNull()!! - nums.minOrNull()!!
            }
        }
    }

    fun solve2() {
        assertThat(calculateEvenlyDivisibleSum(testInput)).isEqualTo(9)
        println("Test 2 passed. Calculating real input...")
        println(calculateEvenlyDivisibleSum(input))
    }

    private fun calculateEvenlyDivisibleSum(input: List<String>): Int {
        return input.sumOf {
            val numbers = it.split("\\s+".toRegex()).map { num -> num.toInt() }
            for (i in numbers.indices) {
                for (j in numbers.indices) {
                    if (i != j && numbers[i] % numbers[j] == 0) {
                        return@sumOf numbers[i] / numbers[j]
                    }
                }
            }
            error("no divisible numbers found")
        }
    }

}
