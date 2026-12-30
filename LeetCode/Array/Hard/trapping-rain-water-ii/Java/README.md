# [407. Trapping Rain Water II](https://leetcode.com/problems/trapping-rain-water-ii/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Hard-ff375f?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `Array` · `Breadth-First Search` · `Heap (Priority Queue)` · `Matrix`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 9 ms | - |
| Memory | 48.4 MB | - |

## Problem Statement

Given an `m x n` integer matrix `heightMap` representing the height of each unit cell in a 2D elevation map, return *the volume of water it can trap after raining*.

**Example 1:**

![Problem diagram](https://assets.leetcode.com/uploads/2021/04/08/trap1-3d.jpg)

```text
Input: heightMap = [[1,4,3,1,3,2],[3,2,1,3,2,4],[2,3,3,2,3,1]]
Output: 4
Explanation: After the rain, water is trapped between the blocks.
We have two small ponds 1 and 3 units trapped.
The total volume of water trapped is 4.
```

**Example 2:**

![Problem diagram](https://assets.leetcode.com/uploads/2021/04/08/trap2-3d.jpg)

```text
Input: heightMap = [[3,3,3,3,3],[3,2,2,2,3],[3,2,1,2,3],[3,2,2,2,3],[3,3,3,3,3]]
Output: 10
```

**Constraints:**

	- `m == heightMap.length`

	- `n == heightMap[i].length`

	- `1 <= m, n <= 200`

	- `0 <= heightMap[i][j] <= 2 * 10^4`

---
*Synced automatically with CodeSync on 2025-10-04.*
