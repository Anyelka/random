package com.random.problems.leetCode.smallestStringWithSwaps

class Solution1 {
    fun smallestStringWithSwaps(s: String, pairs: List<List<Int>>): String {
        /*
        bcad
        0123

        [[0,3],[1,2]]
        b<->d
        c<->a

        [[0,3],[0,2]]
        b<->d
        b<->a

        bcad
            => dcab
                => acdb
            OR
            => acbd
                => dcba
        ONLY 1 FIXED POSITION: 1(c)

            0(b)
            |   \
    1(c)    |    2(a)
            |   /
            3(d)

        two groups: 1: 0,2,3
                    2: 1

        ==========

        dcab
        0123

        [[0,3],[1,2]]
        - define the groups
        2 groups:   1: 0,3  => d,b
                    2: 1,2  => c,a
        - for each group, we sort them lexicographically:
                    1: 0,3  => d,b  ==> b,d
                    2: 1,2  => c,a  ==> c,a
        - write them back to the string
                    => b..d
                    => bacd

        HOW TO IMPLEMENT?
        - define the groups: union-find?
        parent = [0,1,1,0]
                  0,1,2,3
        - for each group:
            (iterate over groups) 0,1
            - find all the numbers for the group: 0: 0,3 => lexicographically sort
            => write them bac to original string

        1 <= s.length <= 10^5
        */

        val n = s.length
        val parent = IntArray(n) { it }
        val size = IntArray(n) { 1 }

        fun find(x: Int): Int {
            if(parent[x] != x) {
                parent[x] = find(parent[x])
            }
            return parent[x]
        }

        fun union(x: Int, y: Int) {
            var rootX = find(x)
            var rootY = find(y)
            if (rootX == rootY) return

            if (size[rootX] < size[rootY]) {
                val temp = rootX
                rootX = rootY
                rootY = temp
            }

            parent[rootY] = rootX
            size[rootX] += size[rootY]
        }

        for(pair in pairs) {
            val (u,v) = pair
            union(u,v)
        }
        val result = s.toCharArray().toMutableList()

        val groups = mutableMapOf<Int, MutableList<Int>>()
        for(i in 0 until n) {
            groups.getOrPut(find(i)) { mutableListOf() }.add(i)
        }

        for(indices in groups.values) {
            val chars = indices.map { s[it] }.sorted()
            indices.forEachIndexed { i, index -> result[index] = chars[i] }
        }

        return result.joinToString("")
    }
}