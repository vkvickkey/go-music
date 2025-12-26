package com.iven.musicplayergo.utils

import java.util.Comparator

class NaturalOrderComparator : Comparator<String> {

    override fun compare(o1: String, o2: String): Int {
        val la = o1.length
        val lb = o2.length
        var ka = 0
        var kb = 0
        while (true) {
            if (ka == la) return if (kb == lb) 0 else -1
            if (kb == lb) return 1

            val ca = o1[ka]
            val cb = o2[kb]

            if (Character.isDigit(ca) && Character.isDigit(cb)) {
                val na = getNumber(o1, la, ka)
                val nb = getNumber(o2, lb, kb)

                if (na.first != nb.first) return na.first.compareTo(nb.first)

                ka = na.second
                kb = nb.second
            } else if (ca < cb) {
                return -1
            } else if (ca > cb) {
                return 1
            } else {
                ka++
                kb++
            }
        }
    }

    private fun getNumber(s: String, l: Int, k: Int): Pair<Int, Int> {
        var k = k
        var n = 0
        while (k < l) {
            val c = s[k]
            if (!Character.isDigit(c)) break
            n = n * 10 + (c - '0')
            k++
        }
        return Pair(n, k)
    }
}
