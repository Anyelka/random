package com.random.problems.adventOfCode.twentySix.day1

import com.random.problems.other.dragonByte.twentyFive.round1.binary.getResourceAsText
import kotlin.time.measureTime

const val FILE_PATH = "/adventOfCode/2026/day1/TestCase1"

fun main() {
    val lines = getResourceAsText(FILE_PATH)!!.lines()

    val timeTaken = measureTime {
        println("AOC day 1 - Part 1 solution: ${Part1.getProductOfThreeMostCommonIds(lines)}")
        println("AOC day 1 - Part 2 solution: ${Part2.getProductOfThreeLeastCommonIds(lines)}")
    }
    println("       -> Time taken: $timeTaken")
}

object Part1 {
    fun getProductOfThreeMostCommonIds(lines: List<String>): Int {
        val frequencyMap = mutableMapOf<Int, Int>()
        for(line in lines) {
            val num = line.toInt()
            frequencyMap[num] = (frequencyMap[num] ?: 0) + 1
        }
        val sortedByFrequency = frequencyMap.entries.sortedBy { -it.value }.map { it.key }
        return sortedByFrequency[0] * sortedByFrequency[1] * sortedByFrequency[2]
    }
}

object Part2 {
    fun getProductOfThreeLeastCommonIds(lines: List<String>): Int {
        val frequencyMap = mutableMapOf<Int, Int>()
        for(line in lines) {
            val num = line.toInt()
            frequencyMap[num] = (frequencyMap[num] ?: 0) + 1
        }
        val sortedByFrequency = frequencyMap.entries.sortedBy { it.value }.map { it.key }
        return sortedByFrequency[0] * sortedByFrequency[1] * sortedByFrequency[2]
    }
}