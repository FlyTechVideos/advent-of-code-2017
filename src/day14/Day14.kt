package day14

import Assert.Companion.assertThat
import day10.Day10

class Day14 {

    private val testInput = InputReader.readInput(14, test = true)[0]
    private val input = InputReader.readInput(14, test = false)[0]

    fun solve1() {
        assertThat(countSquares(testInput)).isEqualTo(8108)
        println("Test 1 passed. Calculating real input...")
        println(countSquares(input))
    }

    private fun countSquares(input: String): Int {
        val day10 = Day10()
        return (0..127)
            .map { "$input-$it" }
            .map { day10.calculateTheExtremelyConvolutedNumber(it) }.sumOf {
                it.map { hex -> hex.digitToInt(16).toString(2).padStart(4, '0') }
                    .joinToString("")
                    .count { it == '1' }
            }
    }

    fun solve2() {
        assertThat(countRegions(testInput)).isEqualTo(1242)
        println("Test 2 passed. Calculating real input...")
        println(countRegions(input))
    }

    private fun countRegions(input: String): Int {
        val day10 = Day10()
        val grid = (0..127)
            .map { "$input-$it" }
            .map { day10.calculateTheExtremelyConvolutedNumber(it) }.map {
                it.map { hex -> hex.digitToInt(16).toString(2).padStart(4, '0')
                    .map { if (it == '1') '#' else '.' }}
                    .flatMap { it.toList() }
                    .toMutableList()
            }.toMutableList()

        var regionCount = 0
        var location = findNextLocation(grid)
        while (location != null) {
            val floodFillLocations = ArrayDeque(listOf(location))
            while (floodFillLocations.isNotEmpty()) {
                val (x, y) = floodFillLocations.removeFirst()
                if (grid[y][x] == '#') {
                    grid[y][x] = '.'
                    if (x > 0) floodFillLocations.add(x - 1 to y)
                    if (x < 127) floodFillLocations.add(x + 1 to y)
                    if (y > 0) floodFillLocations.add(x to y - 1)
                    if (y < 127) floodFillLocations.add(x to y + 1)
                }
            }
            regionCount++
            location = findNextLocation(grid)
        }
        return regionCount
    }

    private fun findNextLocation(grid: MutableList<MutableList<Char>>): Pair<Int, Int>? =
        grid.indices.flatMap { y -> grid[y].indices.map { x -> x to y } }
            .firstOrNull { (x, y) -> grid[y][x] == '#' }
}
