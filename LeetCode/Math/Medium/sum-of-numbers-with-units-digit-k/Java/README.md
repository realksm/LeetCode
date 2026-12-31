# [2310. Sum of Numbers With Units Digit K](https://leetcode.com/problems/sum-of-numbers-with-units-digit-k/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `Math` · `Dynamic Programming` · `Greedy` · `Enumeration`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 1 ms | - |
| Memory | 40.2 MB | - |

## Problem Statement

Given two integers `num` and `k`, consider a set of positive integers with the following properties:

	- The units digit of each integer is `k`.

	- The sum of the integers is `num`.

Return *the **minimum** possible size of such a set, or *`-1`* if no such set exists.*

Note:

	- The set can contain multiple instances of the same integer, and the sum of an empty set is considered `0`.

	- The **units digit** of a number is the rightmost digit of the number.

**Example 1:**

```text
Input: num = 58, k = 9
Output: 2
Explanation:
One valid set is [9,49], as the sum is 58 and each integer has a units digit of 9.
Another valid set is [19,39].
It can be shown that 2 is the minimum possible size of a valid set.
```

**Example 2:**

```text
Input: num = 37, k = 2
Output: -1
Explanation: It is not possible to obtain a sum of 37 using only integers that have a units digit of 2.
```

**Example 3:**

```text
Input: num = 0, k = 7
Output: 0
Explanation: The sum of an empty set is considered 0.
```

**Constraints:**

	- `0 <= num <= 3000`

	- `0 <= k <= 9`

---
*Synced automatically with CodeSync on 2025-08-01.*
