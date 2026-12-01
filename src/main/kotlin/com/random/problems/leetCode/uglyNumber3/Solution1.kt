package com.random.problems.leetCode.uglyNumber3

import java.util.PriorityQueue

class Solution1 {
    fun nthUglyNumber(n: Int, a: Int, b: Int, c: Int): Int {
        return nthUglyNumber2(n,a,b,c)
    }

    // 1. Min heap:
    //  TC: O(n * log(n))
    fun nthUglyNumber1(n: Int, a: Int, b: Int, c: Int): Int {
        var left = n
        var num = 0
        val minHeap = PriorityQueue<Pair<Int, Int>>(Comparator.comparing { it.first })
        minHeap.addAll(listOf(a to a,b to b,c to c))
        while(left != 0) {
            var next = minHeap.poll()
            while(next.first == num) {
                next = minHeap.poll()
            }
            num = next.first
            minHeap.add(num + next.second to next.second)
            left--
        }
        return num
    }

    // 2. Binary search with inclusion - exclusion formula
    fun nthUglyNumber2(n: Int, a: Int, b: Int, c: Int): Int {
        fun gcd(x: Long, y: Long): Long {
            return if(y == 0L) x else gcd(y, x % y)
        }

        fun lcm(x: Long, y: Long): Long {
            return x / gcd(x,y) * y
        }

        val aLong = a.toLong()
        val bLong = b.toLong()
        val cLong = c.toLong()
        val lcmAb = lcm(aLong,bLong)
        val lcmBc = lcm(bLong,cLong)
        val lcmAc = lcm(aLong,cLong)
        val lcmAbc = lcm(lcmAb, cLong)

        fun uglyNumberCount(n : Long): Long {
            // The number of numbers divisible by a, b or c:
            //   the number of numbers divisible by a +
            //   the number of numbers divisible by b +
            //   the number of numbers divisible by c
            //   - the number of numbers divisible by (a and b)
            //   - the number of numbers divisible by (a and c)
            //   - the number of numbers divisible by (b and c)
            //   + the number of numbers divisible by (a and b and c)

            // 1. for n, there are n / a numbers divisible by a
            // 2. for n, there are n / lcm(a,b) numbers divisible by both a and b
            //          - they are divisible by lcm(a,b)
            // 3. same applies for a,b,c
            return (n / a  + n / b + n /c) - (n / lcmAb + n / lcmBc + n /lcmAc) + ( n / lcmAbc)
        }

        var left = 0L
        var right = Int.MAX_VALUE.toLong()
        while(left < right) {
            val mid = (left + right) / 2
            if(uglyNumberCount(mid) >= n) {
                // it needs to be set to mid, because if we have uglyNumberCount(n) == n,
                //      we found the solution
                right = mid
            } else {
                left = mid + 1
            }
        }
        return left.toInt()
    }

}