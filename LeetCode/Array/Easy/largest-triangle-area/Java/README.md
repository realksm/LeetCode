# [812. Largest Triangle Area](https://leetcode.com/problems/largest-triangle-area/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `Array` · `Math` · `Geometry` · `Polygons`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 10 ms | - |
| Memory | 42 MB | - |

## Problem Statement

Given an array of points on the **X-Y** plane `points` where `points[i] = [x_i, y_i]`, return *the area of the largest triangle that can be formed by any three different points*. Answers within `10^-5` of the actual answer will be accepted.

**Example 1:**

![Problem diagram](https://s3-lc-upload.s3.amazonaws.com/uploads/2018/04/04/1027.png)

```text
Input: points = [[0,0],[0,1],[1,0],[0,2],[2,0]]
Output: 2.00000
Explanation: The five points are shown in the above figure. The red triangle is the largest.
```

**Example 2:**

```text
Input: points = [[1,0],[0,0],[0,1]]
Output: 0.50000
```

**Constraints:**

	- `3 <= points.length <= 50`

	- `-50 <= x_i, y_i <= 50`

	- All the given points are **unique**.

---
*Synced automatically with CodeSync on 2025-09-27.*
