package com.random.problems.adventOfCode.twentySix.day3

import com.random.problems.other.dodgeball.test
import com.random.problems.other.dragonByte.twentyFive.round1.binary.getResourceAsText
import java.util.function.Function
import java.util.function.IntFunction
import kotlin.time.measureTime

const val FILE_PATH = "/adventOfCode/2026/day3/TestCase"

fun main() {
    val testCases1 = listOf(
        "00",
        "01",
        "02",
        "03",
        "04",
        "05",
        "06",
        "1"
    )

    val testCases2 = listOf(
        "020",
        "021",
        "022",
        "023",
        "024",
        "025",
        "1"
    )

    val timeTaken = measureTime {
        //println("AOC day 1 - Part 1 solution:")
        //testCases1.forEach { printSolution(it, Part1::getSquareCount) }
        println("AOC day 1 - Part 2 solution: ")
        testCases2.forEach { printSolution(it, Part2::getSquareCount) }
    }
    println("       -> Time taken: $timeTaken")
}

fun printSolution(testCase: String, function: Function<List<String>,Int>) {
    val lines = getResourceAsText("$FILE_PATH$testCase")!!.lines()
    val result = function.apply(lines)
    println("    => TestCase$testCase: $result")
}

object Part1 {
    fun getSquareCount(lines: List<String>): Int {
        val squares = MutableList(lines.size) { mutableListOf<Int>() }
        var result = 0
        for(i in lines.indices) {
            for(j in lines[i].indices) {
                if(lines[i][j] == '#') {
                    squares[i].add(j)
                    for (k in 0 until squares[i].lastIndex) {
                        val prevIndex = squares[i][k]
                        val diff = j - prevIndex
                        if (i + diff < lines.size
                            && lines[i + diff][prevIndex] == '#'
                            && lines[i + diff][j] == '#'
                        ) {
                            result++
                        }
                    }
                }
            }
        }
        return result
    }
}

object Part2 {
    fun getSquareCount(lines: List<String>): Int {
        val (n,m) = lines.size to lines[0].length
        val squares = MutableList(lines.size) { mutableListOf<Int>() }
        var result = 0
        for(i in 0 until n) {
            for(j in 0 until m) {
                if(lines[i][j] == '#') {
                    // k is the distance from the original '#'
                    for (k in j+1 until m) {
                        var (nextI, nextJ) = i to k
                        while(nextJ > j && nextI >= 0) {
                            val iDiff = nextI - i
                            val jDiff = nextJ - j
                            if(lines[nextI][nextJ] == '#') {
                                if((i+jDiff) in 0..<n && (nextI+jDiff) in 0..<n
                                    && (j-iDiff) in 0..<m && (nextJ-iDiff) in 0..<n
                                    && lines[i+jDiff][j-iDiff] == '#'
                                    && lines[nextI+jDiff][nextJ-iDiff] == '#') {
                                    result++
                                }
                            }
                            nextI--
                            nextJ--
                        }
                    }
                }
            }
        }
        return result
    }
}