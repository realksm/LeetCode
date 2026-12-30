# [3100. Water Bottles II](https://leetcode.com/problems/water-bottles-ii/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `Math` · `Simulation`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 0 ms | - |
| Memory | 41.3 MB | - |

## Problem Statement

You are given two integers `numBottles` and `numExchange`.

`numBottles` represents the number of full water bottles that you initially have. In one operation, you can perform one of the following operations:

	- Drink any number of full water bottles turning them into empty bottles.

	- Exchange `numExchange` empty bottles with one full water bottle. Then, increase `numExchange` by one.

Note that you cannot exchange multiple batches of empty bottles for the same value of `numExchange`. For example, if `numBottles == 3` and `numExchange == 1`, you cannot exchange `3` empty water bottles for `3` full bottles.

Return *the **maximum** number of water bottles you can drink*.

**Example 1:**

![Problem diagram](https://assets.leetcode.com/uploads/2024/01/28/exampleone1.png)

```text
Input: numBottles = 13, numExchange = 6
Output: 15
Explanation: The table above shows the number of full water bottles, empty water bottles, the value of numExchange, and the number of bottles drunk.
```

**Example 2:**

![Problem diagram](https://assets.leetcode.com/uploads/2024/01/28/example231.png)

```text
Input: numBottles = 10, numExchange = 3
Output: 13
Explanation: The table above shows the number of full water bottles, empty water bottles, the value of numExchange, and the number of bottles drunk.
```

**Constraints:**

	- `1 <= numBottles <= 100 `

	- `1 <= numExchange <= 100`

---
*Synced automatically with CodeSync on 2025-10-04.*
