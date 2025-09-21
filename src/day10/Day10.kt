package day10

import Assert.Companion.assertThat
import InputReader

class Day10 {

    private val testInput = InputReader.readInput(10, test = true)[0].split(",").map { it.toInt() }
    private val input = InputReader.readInput(10, test = false)[0].split(",").map { it.toInt() }

    fun solve1() {
        assertThat(calculateResult(testInput, 5)).isEqualTo(12)
        println("Test 1 passed. Calculating real input...")
        println(calculateResult(input, 256))
    }

    private fun calculateResult(input: List<Int>, listSize: Int): Int {
        val list = (0 until listSize).toMutableList()
        return calculateList(input, list).third.let { list -> list[0] * list[1] }
    }

    private fun calculateList(input: List<Int>, list: MutableList<Int>, initialPosition: Int = 0, initialSkipSize: Int = 0): Triple<Int, Int, List<Int>> {
        var currentPosition = initialPosition
        var skipSize = initialSkipSize
        for (length in input) {
            if (length > list.size) continue
            val sublist = (0 until length).map { list[(currentPosition + it) % list.size] }.reversed()
            for (i in sublist.indices) {
                list[(currentPosition + i) % list.size] = sublist[i]
            }
            currentPosition = (currentPosition + length + skipSize) % list.size
            skipSize++
        }
        return Triple(currentPosition, skipSize, list)

    }

    fun solve2() {
        assertThat(calculateTheExtremelyConvolutedNumber("AoC 2017")).isEqualTo("33efeb34ea91902bb2f59c9920caa6cd")
        println("Test 2 passed. Calculating real input...")
        println(calculateTheExtremelyConvolutedNumber(input.joinToString(",")))
    }

    fun calculateTheExtremelyConvolutedNumber(input: String): String {
        val lengths = input.map { it.code } + listOf(17, 31, 73, 47, 23)
        val listSize = 256
        val list = (0 until listSize).toMutableList()
        var currentPosition = 0
        var skipSize = 0
        repeat(64) {
            val result = calculateList(lengths, list, currentPosition, skipSize)
            currentPosition = result.first
            skipSize = result.second
        }
        return (0 until 16).joinToString("") { block ->
            list.subList(block * 16, block * 16 + 16).reduce { acc, i -> acc xor i }
                .toString(16).padStart(2, '0')
        }
    }

}
