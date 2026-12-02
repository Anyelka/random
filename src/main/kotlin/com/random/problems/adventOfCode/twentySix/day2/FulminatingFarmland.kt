package com.random.problems.adventOfCode.twentySix.day2

import com.random.problems.adventOfCode.twentySix.day2.Part1.charIndexMap
import com.random.problems.other.dragonByte.twentyFive.round1.binary.getResourceAsText
import com.random.util.shortFormatStringIfNeeded
import kotlin.time.measureTime

const val FILE_PATH = "/adventOfCode/2026/day2/TestCase1"

fun main() {
    val lines = getResourceAsText(FILE_PATH)!!.lines()

    val timeTaken = measureTime {
        println("AOC day 1 - Part 1 solution: ${Part1.getDistanceTraveled(lines)}")
        println("AOC day 1 - Part 2 solution: ${Part2.getDistanceTraveled(lines)}")
    }
    println("       -> Time taken: $timeTaken")

}


const val waypoints = "roygbv"

object Part1 {
    val charIndexMap = waypoints.withIndex().associate { (index, char) -> char to index }

    fun getDistanceTraveled(lines: List<String>): String {
        if(lines.size > 1) {
            return lines.joinToString {
                "\n   => Result for input: '${shortFormatStringIfNeeded(it)}' = " +
                        "${getDistanceTraveled(it)}" }
        }
        return getDistanceTraveled(lines[0]).toString()
    }

    fun getDistanceTraveled(line: String): Int =
        ("r$line")
            .zipWithNext()
            .sumOf { (from, to) -> getDistanceBetween(from, to) }

}

object Part2 {
    fun getDistanceTraveled(lines: List<String>): String {
        if(lines.size > 1) {
            return lines.joinToString {
                "\n   => Result for input: '${shortFormatStringIfNeeded(it)}' = " +
                        "${getDistanceTraveled(it)}" }
        }
        return getDistanceTraveled(lines[0]).toString()
    }

    fun getDistanceTraveled(line: String): Int {
        val charCount = "r$line".groupingBy { it }.eachCount()

        var prev = waypoints.first()
        var sum = 0

        // First add the distances of jumping onto a different waypoint
        for (char in waypoints.drop(1).reversed()) {
            if (char in charCount) {
                sum += getDistanceBetween(prev, char)
                prev = char
            }
        }

        // Lastly add the distances when jumping onto the same waypoint
        return sum + charCount.entries.sumOf { (it.value-1) * waypoints.length }
    }
}

fun getDistanceBetween(start: Char, end: Char): Int =
    ((charIndexMap[end]!! - charIndexMap[start]!! + charIndexMap.size) %
            charIndexMap.size)
        .let { if (it == 0) charIndexMap.size else it }