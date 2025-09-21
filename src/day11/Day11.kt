package day11

import Assert.Companion.assertThat
import InputReader
import day11.Day11.Direction.*
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.sign

class Day11 {
    private val testInput = InputReader.readInput(11, test = true)[0].split(",").map { Direction.parse(it) }
    private val input = InputReader.readInput(11, test = false)[0].split(",").map { Direction.parse(it) }

    fun solve1() {
        assertThat(calculateSteps(listOf(NE, NE, NE))).isEqualTo(3)
        assertThat(calculateSteps(listOf(NE, NE, SW, SW))).isEqualTo(0)
        assertThat(calculateSteps(listOf(NE, NE, S, S))).isEqualTo(2)
        assertThat(calculateSteps(listOf(SE, SW, SE, SW, SW))).isEqualTo(3)
        println("Test 1 passed. Calculating real input...")
        println(calculateSteps(input))
    }

    private fun calculateSteps(input: List<Direction>): Int {
        val sum = input.fold(Pair(0, 0.0)) { d1, d2 -> Pair((d1.first + d2.xDiff), (d1.second + d2.yDiff)) }
        return distanceFromStart(sum)
    }

    private fun distanceFromStart(sum: Pair<Int, Double>): Int {
        if (sum == Pair(0, 0.0)) return 0

        val sameDirectionVector = Direction.findDiagonalForVector(sum)

        var movingPosition = sum
        var stepCount = 0.0
        while (movingPosition.first != 0 && movingPosition.second != 0.0) {
            movingPosition = Pair(
                movingPosition.first - sameDirectionVector.xDiff,
                movingPosition.second - sameDirectionVector.yDiff
            )
            stepCount++
        }
        if (movingPosition.first != 0) {
            stepCount += abs(movingPosition.first)
        } else if (movingPosition.second != 0.0) {
            stepCount += abs(movingPosition.second)
        }
        return stepCount.toInt()
    }

    fun solve2() {
        println(calculateFurthestPoint(input))
    }

    private fun calculateFurthestPoint(input: List<Direction>): Int {
        var max = 0
        input.fold(Pair(0, 0.0)) { d1, d2 ->
            val newPos = Pair((d1.first + d2.xDiff), (d1.second + d2.yDiff))
            max = max(max, distanceFromStart(newPos))
            newPos
        }
        return max
    }

    enum class Direction(val xDiff: Int, val yDiff: Double) {
        N(0, -1.0),
        NE(1, -0.5),
        SE(1, 0.5),
        S(0, 1.0),
        SW(-1, 0.5),
        NW(-1, -0.5),

        // virtual directions (not in input)
        E(1, 0.0), // NE + SE
        W(-1, 0.0) // NW + SW
        ;

        companion object {
            fun parse(raw: String): Direction {
                return entries.find { it.name == raw.uppercase() } ?: error("Unknown direction: $raw")
            }

            fun findDiagonalForVector(position: Pair<Int, Double>): Direction {
                return entries.find {
                    it.xDiff.sign == position.first.sign &&
                            it.yDiff.sign == position.second.sign
                }!!
            }
        }
    }
}
