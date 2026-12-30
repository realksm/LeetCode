# [135. Candy](https://leetcode.com/problems/candy/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Hard-ff375f?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `Array` · `Greedy`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 3 ms | - |
| Memory | 46.1 MB | - |

## Problem Statement

There are `n` children standing in a line.

Each child is assigned a rating value given in the integer array `ratings`.

You are giving candies to these children subjected to the following requirements:

	- Each child must have **at least** one candy.

	- Children with a **higher** rating get more candies than their neighbors.

Return the **minimum** number of candies you need to have to distribute the candies to the children.

**Example 1:**

```text
Input: ratings = [1,0,2]
Output: 5
Explanation: You can allocate to the first, second and third child with 2, 1, 2 candies respectively.
```

**Example 2:**

```text
Input: ratings = [1,2,2]
Output: 4
Explanation: You can allocate to the first, second and third child with 1, 2, 1 candies respectively.
The third child gets 1 candy because it satisfies the above two conditions.
```

**Constraints:**

	- `1 <= n == ratings.length <= 5 * 10^4`

	- `0 <= ratings[i] <= 5 * 10^4`

---
*Synced automatically with CodeSync on 2025-09-07.*
