# [892. Surface Area of 3D Shapes](https://leetcode.com/problems/surface-area-of-3d-shapes/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `Array` · `Math` · `Geometry` · `Matrix`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 4 ms | - |
| Memory | 43.8 MB | - |

## Problem Statement

You are given an `n x n` `grid` where you have placed some `1 x 1 x 1` cubes. Each value `v = grid[i][j]` represents a tower of `v` cubes placed on top of cell `(i, j)`.

After placing these cubes, you have decided to glue any directly adjacent cubes to each other, forming several irregular 3D shapes.

Return *the total surface area of the resulting shapes*.

**Note:** The bottom face of each shape counts toward its surface area.

**Example 1:**

![Problem diagram](https://assets.leetcode.com/uploads/2021/01/08/tmp-grid2.jpg)

```text
Input: grid = [[1,2],[3,4]]
Output: 34
```

**Example 2:**

![Problem diagram](https://assets.leetcode.com/uploads/2021/01/08/tmp-grid4.jpg)

```text
Input: grid = [[1,1,1],[1,0,1],[1,1,1]]
Output: 32
```

**Example 3:**

![Problem diagram](https://assets.leetcode.com/uploads/2021/01/08/tmp-grid5.jpg)

```text
Input: grid = [[2,2,2],[2,1,2],[2,2,2]]
Output: 46
```

**Constraints:**

	- `n == grid.length == grid[i].length`

	- `1 <= n <= 50`

	- `0 <= grid[i][j] <= 50`

---
*Synced automatically with CodeSync on 2025-09-09.*
