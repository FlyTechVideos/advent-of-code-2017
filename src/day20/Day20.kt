package day20

import Assert.Companion.assertThat
import kotlin.math.absoluteValue

class Day20 {

    private val testInput = InputReader.readInput(20, test = true).map { VectorSet.parse(it) }
    private val input = InputReader.readInput(20, test = false).map { VectorSet.parse(it) }

    fun solve1() {
        assertThat(findClosestParticle(testInput)).isEqualTo(0)
        println("Test 1 passed. Calculating real input...")
        println(findClosestParticle(input))
    }

    private fun findClosestParticle(input: List<VectorSet>): Int {
        val particleWithMinAcceleration = input.mapIndexed { i, it -> i to it }.minBy { (_, it) ->
            it.a.x.absoluteValue + it.a.y.absoluteValue + it.a.z.absoluteValue
        }

        return particleWithMinAcceleration.first
    }

    fun solve2() {
        println(pretendTimePasses(input))
    }

    private fun pretendTimePasses(originalInput: List<VectorSet>): Int {
        var input = originalInput
        repeat(1000) {
            val next = input.map { it.next() }
            val groupedByPosition = next.groupBy { it.p }
            val withoutCollisions = groupedByPosition.filter { it.value.size == 1 }.flatMap { it.value }
            println("After $it steps, ${withoutCollisions.size} particles remain")
            input = withoutCollisions
        }
        return input.size
    }

    data class VectorSet(val p: Vector, val v: Vector, val a: Vector) {
        fun next() = VectorSet(
            p = p + v + a,
            v = v + a,
            a = a
        )

        companion object {
            fun parse(str: String): VectorSet {
                val split = str.split(", ")
                return VectorSet(
                    p = split[0].drop(3).dropLast(1).split(",").let { Vector(it[0].toLong(), it[1].toLong(), it[2].toLong()) },
                    v = split[1].drop(3).dropLast(1).split(",").let { Vector(it[0].toLong(), it[1].toLong(), it[2].toLong()) },
                    a = split[2].drop(3).dropLast(1).split(",").let { Vector(it[0].toLong(), it[1].toLong(), it[2].toLong()) },
                )
            }
        }
    }
    data class Vector(val x: Long, val y: Long, val z: Long) {
        operator fun plus(other: Vector): Vector {
            return Vector(this.x + other.x, this.y + other.y, this.z + other.z)
        }

        operator fun times(other: Long): Vector {
            return Vector(this.x * other, this.y * other, this.z * other)
        }
    }
}
