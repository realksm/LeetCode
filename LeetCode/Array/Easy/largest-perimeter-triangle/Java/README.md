# [976. Largest Perimeter Triangle](https://leetcode.com/problems/largest-perimeter-triangle/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `Array` · `Math` · `Greedy` · `Sorting` · `Quicksort` · `Polygons`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 9 ms | - |
| Memory | 45 MB | - |

## Problem Statement

Given an integer array `nums`, return *the largest perimeter of a triangle with a non-zero area, formed from three of these lengths*. If it is impossible to form any triangle of a non-zero area, return `0`.

**Example 1:**

```text
Input: nums = [2,1,2]
Output: 5
Explanation: You can form a triangle with three side lengths: 1, 2, and 2.
```

**Example 2:**

```text
Input: nums = [1,2,1,10]
Output: 0
Explanation:
You cannot use the side lengths 1, 1, and 2 to form a triangle.
You cannot use the side lengths 1, 1, and 10 to form a triangle.
You cannot use the side lengths 1, 2, and 10 to form a triangle.
As we cannot use any three side lengths to form a triangle of non-zero area, we return 0.
```

**Constraints:**

	- `3 <= nums.length <= 10^4`

	- `1 <= nums[i] <= 10^6`

---
*Synced automatically with CodeSync on 2025-09-28.*
