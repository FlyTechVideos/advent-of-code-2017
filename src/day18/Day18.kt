package day18

import Assert.Companion.assertThat

class Day18 {

    private val testInput = InputReader.readInput(18, test = true).map { Instruction.parse(it) }
    private val input = InputReader.readInput(18, test = false).map { Instruction.parse(it) }

    fun solve1() {
        assertThat(findRecoveredFrequency(testInput)).isEqualTo(4)
        println("Test 1 passed. Calculating real input...")
        println(findRecoveredFrequency(input))
    }

    private fun findRecoveredFrequency(input: List<Instruction>): Long {
        val memory = mutableMapOf<String, Long>()
        var index = 0
        while (Instruction.lastRecoveredFrequency == null) {
            index += input[index].execute(memory)
        }
        val freq = Instruction.lastRecoveredFrequency!!
        Instruction.lastSentFrequency = null
        Instruction.lastRecoveredFrequency = null
        return freq
    }

    fun solve2() {
        println(howManyTimesDidBSendSomethingOutLongAnswerPls(input))
    }

    private fun howManyTimesDidBSendSomethingOutLongAnswerPls(input: List<Instruction>): Int {
        val memoryA = mutableMapOf<String, Long>()
        val memoryB = mutableMapOf<String, Long>()

        memoryA["p"] = 0
        memoryB["p"] = 1
        var indexA = 0
        var indexB = 0

        val sendQueueA = ArrayDeque<Long>()
        val sendQueueB = ArrayDeque<Long>()
        val recvQueueA = sendQueueB
        val recvQueueB = sendQueueA

        var sendBCounter = 0
        while (indexA < input.size || indexB < input.size) {
            if (indexB >= input.size && input[indexA] is Rcv && recvQueueA.isEmpty()) {
                // Deadlock A
                break
            } else if (indexA >= input.size && input[indexB] is Rcv && recvQueueB.isEmpty()) {
                // Deadlock B
                break
            } else if (
                indexA < input.size &&
                indexB < input.size &&
                input[indexA] is Rcv && recvQueueA.isEmpty() &&
                input[indexB] is Rcv && recvQueueB.isEmpty()
            ) {
                // Deadlock A+B
                break
            }

            if (indexA < input.size) {
                indexA += input[indexA].execute(memoryA, sendQueueA, recvQueueA)
            }
            if (indexB < input.size) {
                if (input[indexB] is Snd) {
                    sendBCounter++
                }
                indexB += input[indexB].execute(memoryB, sendQueueB, recvQueueB)
            }
        }

        return sendBCounter
    }

    abstract class Instruction {
        companion object {
            var lastSentFrequency: Long? = null
            var lastRecoveredFrequency: Long? = null

            fun parse(str: String): Instruction {
                val split = str.split(" ")
                return when (split[0]) {
                    "snd" -> Snd(split[1])
                    "set" -> Set(split[1], split[2])
                    "add" -> Add(split[1], split[2])
                    "mul" -> Mul(split[1], split[2])
                    "mod" -> Mod(split[1], split[2])
                    "rcv" -> Rcv(split[1])
                    "jgz" -> Jgz(split[1], split[2])
                    else -> error("Unknown instruction")
                }
            }
        }

        abstract fun execute(
            memory: MutableMap<String, Long>,
            sendQueue: ArrayDeque<Long>? = null,
            recvQueue: ArrayDeque<Long>? = null
        ): Int

        protected fun resolve(src: String, memory: MutableMap<String, Long>): Long {
            return src.toLongOrNull() ?: memory.getOrDefault(src, 0)
        }
    }

    data class Snd(val frequency: String) : Instruction() {
        override fun execute(
            memory: MutableMap<String, Long>,
            sendQueue: ArrayDeque<Long>?,
            recvQueue: ArrayDeque<Long>?
        ): Int {
            if (sendQueue == null || recvQueue == null) {
                lastSentFrequency = resolve(frequency, memory)
            } else {
                sendQueue.add(resolve(frequency, memory))
            }
            return 1
        }
    }

    data class Set(val target: String, val source: String) : Instruction() {
        override fun execute(
            memory: MutableMap<String, Long>,
            sendQueue: ArrayDeque<Long>?,
            recvQueue: ArrayDeque<Long>?
        ): Int {
            memory[target] = resolve(source, memory)
            return 1
        }
    }

    data class Add(val target: String, val source: String) : Instruction() {
        override fun execute(
            memory: MutableMap<String, Long>,
            sendQueue: ArrayDeque<Long>?,
            recvQueue: ArrayDeque<Long>?
        ): Int {
            memory[target] = resolve(target, memory) + resolve(source, memory)
            return 1
        }
    }

    data class Mul(val target: String, val source: String) : Instruction() {
        override fun execute(
            memory: MutableMap<String, Long>,
            sendQueue: ArrayDeque<Long>?,
            recvQueue: ArrayDeque<Long>?
        ): Int {
            memory[target] = resolve(target, memory) * resolve(source, memory)
            return 1
        }
    }

    data class Mod(val target: String, val source: String) : Instruction() {
        override fun execute(
            memory: MutableMap<String, Long>,
            sendQueue: ArrayDeque<Long>?,
            recvQueue: ArrayDeque<Long>?
        ): Int {
            memory[target] = resolve(target, memory) % resolve(source, memory)
            return 1
        }
    }

    data class Rcv(val target: String) : Instruction() {
        override fun execute(
            memory: MutableMap<String, Long>,
            sendQueue: ArrayDeque<Long>?,
            recvQueue: ArrayDeque<Long>?
        ): Int {
            if (sendQueue == null || recvQueue == null) {
                if (resolve(target, memory) != 0L) {
                    lastRecoveredFrequency = lastSentFrequency
                }
            } else if (recvQueue.isEmpty()) {
                return 0
            } else {
                memory[target] = recvQueue.removeFirst()
            }
            return 1
        }
    }

    data class Jgz(val target: String, val source: String) : Instruction() {
        override fun execute(
            memory: MutableMap<String, Long>,
            sendQueue: ArrayDeque<Long>?,
            recvQueue: ArrayDeque<Long>?
        ): Int {
            if (resolve(target, memory) > 0) {
                return resolve(source, memory).toInt()
            }
            return 1
        }
    }

}
