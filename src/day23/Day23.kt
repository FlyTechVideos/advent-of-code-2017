package day23

import InputReader
import java.math.BigInteger

class Day23 {

    private val input = InputReader.readInput(23, test = false).map { Instruction.parse(it) }

    fun solve1() {
        println(countMuls(input))
    }

    private fun countMuls(input: List<Instruction>): Int {
        val memory = mutableMapOf<String, Long>()
        var index = 0
        var muls = 0
        while (index < input.size) {
            if (input[index] is Mul) {
                muls++
            }
            index += input[index].execute(memory)
        }
        return muls
    }

    fun solve2() {
        println(runTheEternityKiller())
    }

    private fun runTheEternityKiller(): Long {
        /*
            Real code takes an eternity :')

            looks like this code boils down to counting non-primes
            in the given range with the given step
            (converted from the assembly)

            for (b in 109900L..126900L step 17) {
                f = 1L
                d = 2L
                while (d != b) {
                    e = 2L
                    while (e != b) {
                        if (d * e == b) {
                            f = 0L
                        }
                        e++
                    }
                    d++
                }
            }
        */
        return (109900..126900 step 17).count {
            !BigInteger.valueOf(it.toLong()).isProbablePrime(Int.MAX_VALUE)
        }.toLong()
    }

    abstract class Instruction {
        companion object {
            fun parse(str: String): Instruction {
                val split = str.split(" ")
                return when (split[0]) {
                    "set" -> Set(split[1], split[2])
                    "sub" -> Sub(split[1], split[2])
                    "mul" -> Mul(split[1], split[2])
                    "jnz" -> Jnz(split[1], split[2])
                    else -> error("Unknown instruction")
                }
            }
        }

        abstract fun execute(memory: MutableMap<String, Long>): Int

        protected fun resolve(src: String, memory: MutableMap<String, Long>): Long {
            return src.toLongOrNull() ?: memory.getOrDefault(src, 0)
        }
    }

    data class Set(val target: String, val source: String) : Instruction() {
        override fun execute(memory: MutableMap<String, Long>): Int {
            memory[target] = resolve(source, memory)
            return 1
        }

        override fun toString(): String {
            return "set $target $source"
        }
    }

    data class Sub(val target: String, val source: String) : Instruction() {
        override fun execute(memory: MutableMap<String, Long>): Int {
            memory[target] = resolve(target, memory) - resolve(source, memory)
            return 1
        }

        override fun toString(): String {
            return "sub $target $source"
        }
    }

    data class Mul(val target: String, val source: String) : Instruction() {
        override fun execute(memory: MutableMap<String, Long>): Int {
            memory[target] = resolve(target, memory) * resolve(source, memory)
            return 1
        }

        override fun toString(): String {
            return "mul $target $source"
        }
    }

    data class Jnz(val target: String, val source: String) : Instruction() {
        override fun execute(memory: MutableMap<String, Long>): Int {
            if (resolve(target, memory) != 0L) {
                return resolve(source, memory).toInt()
            }
            return 1
        }

        override fun toString(): String {
            return "jnz $target $source"
        }
    }
}
