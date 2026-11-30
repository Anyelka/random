package com.random.problems.leetCode.processRestrictedFriendRequests

class Solution1 {
    // Union-find with path compression and union-by-size
    // TC: O(requests) * O(restrictions) * ~O(1) (inverse ackermann function)
    // O(R * K * α(n))
    fun friendRequests(n: Int, restrictions: Array<IntArray>, requests: Array<IntArray>): BooleanArray {
        val result = BooleanArray(requests.size) { true }

        val parent = IntArray(n) { it }
        val size = IntArray(n) { 1 }

        fun find(node: Int): Int {
            if(parent[node] == node) return node
            parent[node] = find(parent[node])
            return parent[node]
        }

        fun union(x: Int, y: Int) {
            val rootX = find(x)
            val rootY = find(y)
            if (rootX == rootY) return
            else if(size[rootX] > size[rootY]) {
                parent[rootY] = rootX
                size[rootX] += size[rootY]
            } else {
                parent[rootX] = rootY
                size[rootY] += size[rootX]
            }
        }

        for((i,request) in requests.withIndex()) {
            val (u,v) = request
            val rootU = find(u)
            val rootV = find(v)
            for((x, y) in restrictions) {
                val rootX = find(x)
                val rootY = find(y)
                if((rootU == rootX && rootV == rootY) || (rootU == rootY && rootV == rootX)) {
                    result[i] = false
                    break
                }
            }
            if(result[i]) {
                union(u, v)
            }
        }
        return result
    }
}