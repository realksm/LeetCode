# [1039. Minimum Score Triangulation of Polygon](https://leetcode.com/problems/minimum-score-triangulation-of-polygon/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `Array` · `Dynamic Programming` · `Triangulation` · `Polygons`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 5 ms | - |
| Memory | 41.1 MB | - |

## Problem Statement

You have a convex `n`-sided polygon where each vertex has an integer value. You are given an integer array `values` where `values[i]` is the value of the `i^th` vertex in **clockwise order**.

**Polygon** **triangulation** is a process where you divide a polygon into a set of triangles and the vertices of each triangle must also be vertices of the original polygon. Note that no other shapes other than triangles are allowed in the division. This process will result in `n - 2` triangles.

You will **triangulate** the polygon. For each triangle, the *weight* of that triangle is the product of the values at its vertices. The total score of the triangulation is the sum of these *weights* over all `n - 2` triangles.

Return the* minimum possible score *that you can achieve with some* ***triangulation*** *of the polygon.

**Example 1:**

**![Problem diagram](https://assets.leetcode.com/uploads/2025/10/23/ex0-2.png)**

**Input:** values = [1,2,3]

**Output:** 6

**Explanation:** The polygon is already triangulated, and the score of the only triangle is 6.

**Example 2:**

![Problem diagram](https://assets.leetcode.com/uploads/2025/10/23/ex1-2.png)

**Input:** values = [3,7,4,5]

**Output:** 144

**Explanation:** There are two triangulations, with possible scores: 3*7*5 + 4*5*7 = 245, or 3*4*5 + 3*4*7 = 144.

The minimum score is 144.

**Example 3:**

**![Problem diagram](https://assets.leetcode.com/uploads/2025/10/23/ex2.png)​​​​​​​**

**Input:** values = [1,3,1,4,1,5]

**Output:** 13

**Explanation:** The minimum score triangulation is 1*1*3 + 1*1*4 + 1*1*5 + 1*1*1 = 13.

**Constraints:**

	- `n == values.length`

	- `3 <= n <= 50`

	- `1 <= values[i] <= 100`

---
*Synced automatically with CodeSync on 2025-09-29.*
