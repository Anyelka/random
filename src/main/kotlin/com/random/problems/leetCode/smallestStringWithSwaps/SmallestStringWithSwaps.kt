package com.random.problems.leetCode.smallestStringWithSwaps

import com.random.util.testWithMeasuredTime

fun main() {
    val input = listOf(
        ("dcab" to listOf(listOf(0,3),listOf(1,2))) to "bacd",
        ("dcab" to listOf(listOf(0,3),listOf(1,2),listOf(0,2))) to "abcd",
        ("cba" to listOf(listOf(0,1),listOf(1,2))) to "abc",
        ("jdscjwwepvcapolxabvbmxlgdspohkrfdspophwqqwadsbabfxcagpfidasvaaghpoxsvpafwpthivkxcoqgrblxoiqvbtregvcxzpbqigr" to listOf(listOf(0,3),listOf(1,2),listOf(3,9),listOf(11,2),listOf(2,7),listOf(6,9),listOf(4,0),listOf(22,43),listOf(35,5),listOf(45,4),listOf(11,25),listOf(23,22),listOf(2,51))) to "baacjojdpvcepolxabvbmxdgdspohkrfdspwphwqqwalswabfxcsgpfidasvaaghpoxsvpafwpthivkxcoqgrblxoiqvbtregvcxzpbqigr"

    )

    input.forEach {
        val (s, pairs) = it.first
        it.testWithMeasuredTime { Solution1().smallestStringWithSwaps(s, pairs) }
    }

}