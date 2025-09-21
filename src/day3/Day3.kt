package day3

import Assert.Companion.assertThat
import kotlin.math.abs

class Day3 {

    private val testInput = InputReader.readInput(3, test = true)[0].toInt()
    private val input = InputReader.readInput(3, test = false)[0].toInt()

    fun solve1() {
        assertThat(calculateSteps(testInput)).isEqualTo(31)
        println("Test 1 passed. Calculating real input...")
        println(calculateSteps(input))
    }

    private fun calculateSteps(input: Int): Int {
        var root: Int? = null
        var square: Int? = null
        for (i in 1..100000000 step 2) {
            if (i * i >= input) {
                val i2 = i * i
                val j2 = (i - 2) * (i - 2)
                if (input in (j2 + 1)..i2) {
                    root = i
                    square = i2
                    break
                }
            }
        }

        val lengthOfOneSide = root!!
        val firstNumberOnRightSide = (root - 2) * (root - 2) + 1
        val firstNumberOnTopSide = firstNumberOnRightSide + lengthOfOneSide - 2
        val firstNumberOnLeftSide = firstNumberOnTopSide + lengthOfOneSide - 1
        val firstNumberOnBottomSide = firstNumberOnLeftSide + lengthOfOneSide - 1

        val middle = when (input) {
            in firstNumberOnRightSide until firstNumberOnTopSide ->  firstNumberOnRightSide + lengthOfOneSide / 2 - 1
            in firstNumberOnTopSide until firstNumberOnLeftSide -> firstNumberOnTopSide + lengthOfOneSide / 2
            in firstNumberOnLeftSide until firstNumberOnBottomSide -> firstNumberOnLeftSide + lengthOfOneSide / 2
            in firstNumberOnBottomSide..square!! -> firstNumberOnBottomSide + lengthOfOneSide / 2
            else -> error("Should not happen")
        }

        return abs(input - middle) + lengthOfOneSide / 2
    }

    fun solve2() {
        assertThat(calculateSquare(750)).isEqualTo(806)
        println("Test 2 passed. Calculating real input...")
        println(calculateSquare(input))
    }

    private fun calculateSquare(input: Int): Int {
        val map = mutableMapOf<Pair<Int, Int>, Int>()
        map[0 to 0] = 1

        var x = 0
        var y = 0

        var direction = Direction.RIGHT
        var number = 1
        while (number <= input) {
            val positionToLeft = direction.positionToLeft(x to y)
            if (!map.containsKey(positionToLeft)) {
                direction = direction.turnLeft()
            }
            val newPosition = direction.move(x to y)
            x = newPosition.first
            y = newPosition.second

            number = (x - 1 to y - 1).let { map.getOrDefault(it, 0) } +
                    (x - 1 to y).let { map.getOrDefault(it, 0) } +
                    (x - 1 to y + 1).let { map.getOrDefault(it, 0) } +
                    (x to y - 1).let { map.getOrDefault(it, 0) } +
                    (x to y + 1).let { map.getOrDefault(it, 0) } +
                    (x + 1 to y - 1).let { map.getOrDefault(it, 0) } +
                    (x + 1 to y).let { map.getOrDefault(it, 0) } +
                    (x + 1 to y + 1).let { map.getOrDefault(it, 0) }

            map[x to y] = number
        }
        return number
    }

    enum class Direction {
        UP, DOWN, LEFT, RIGHT;

        fun move(position: Pair<Int, Int>): Pair<Int, Int> {
            return when (this) {
                UP -> position.first to position.second + 1
                DOWN -> position.first to position.second - 1
                LEFT -> position.first - 1 to position.second
                RIGHT -> position.first + 1 to position.second
            }
        }

        fun positionToLeft(position: Pair<Int, Int>): Pair<Int, Int> {
            return when (this) {
                UP -> position.first - 1 to position.second
                DOWN -> position.first + 1 to position.second
                LEFT -> position.first to position.second - 1
                RIGHT -> position.first to position.second + 1
            }
        }

        fun turnLeft(): Direction {
            return when (this) {
                UP -> LEFT
                DOWN -> RIGHT
                LEFT -> DOWN
                RIGHT -> UP
            }
        }
    }
}
