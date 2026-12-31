# [686. Repeated String Match](https://leetcode.com/problems/repeated-string-match/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `String` · `String Matching` · `Z Algorithm` · `Knuth–Morris–Pratt Algorithm` · `Boyer–Moore String-Search Algorithm`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 262 ms | - |
| Memory | 42.6 MB | - |

## Problem Statement

You are given two strings `a` and `b`​​​​​​​ consisting of lowercase English letters​​​​​​​.

Return the **minimum** number of times you should repeat string `a` so that string `b` is a **substring** of it. If it is **impossible** for `b`​​​​​​ to be a substring of `a` after repeating it, return -1.

**Note:** string `"abc"` repeated 0 times is `""`, repeated 1 time is `"abc"` and repeated 2 times is `"abcabc"`.

A **subarray** is a contiguous sequence of elements within an array.

**Example 1:**

```text
Input: a = "abcd", b = "cdabcdab"
Output: 3
Explanation: We return 3 because by repeating a three times "abcdabcdabcd", b is a substring of it.
```

**Example 2:**

```text
Input: a = "a", b = "aa"
Output: 2
```

**Constraints:**

	- `1 <= a.length, b.length <= 10^4`

	- `a` and `b` consist of lowercase English letters.

---
*Synced automatically with CodeSync on 2025-08-04.*
