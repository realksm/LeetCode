# [324. Wiggle Sort II](https://leetcode.com/problems/wiggle-sort-ii/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `Array` · `Divide and Conquer` · `Greedy` · `Sorting` · `Quickselect`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 6 ms | - |
| Memory | 47.4 MB | - |

## Problem Statement

Given an integer array `nums`, reorder it such that `nums[0] < nums[1] > nums[2] < nums[3]...`.

You may assume the input array always has a valid answer.

**Example 1:**

```text
Input: nums = [1,5,1,1,6,4]
Output: [1,6,1,5,1,4]
Explanation: [1,4,1,5,1,6] is also accepted.
```

**Example 2:**

```text
Input: nums = [1,3,2,2,3,1]
Output: [2,3,1,3,1,2]
```

**Constraints:**

	- `1 <= nums.length <= 5 * 10^4`

	- `0 <= nums[i] <= 5000`

	- It is guaranteed that there will be an answer for the given input `nums`.

**Follow Up:** Can you do it in `O(n)` time and/or **in-place** with `O(1)` extra space?

---
*Synced automatically with CodeSync on 2025-08-01.*
