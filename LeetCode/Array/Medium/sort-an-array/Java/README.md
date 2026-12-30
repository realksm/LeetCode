# [912. Sort an Array](https://leetcode.com/problems/sort-an-array/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `Array` · `Divide and Conquer` · `Sorting` · `Heap (Priority Queue)` · `Merge Sort` · `Bucket Sort` · `Radix Sort` · `Counting Sort`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 28 ms | Beats 45.14% |
| Memory | 82.5 MB | Beats 69.09% |

## Problem Statement

Given an array of integers `nums`, sort the array in ascending order and return it.

You must solve the problem **without using any built-in** functions in `O(nlog(n))` time complexity and with the smallest space complexity possible.

**Example 1:**

```text
Input: nums = [5,2,3,1]
Output: [1,2,3,5]
Explanation: After sorting the array, the positions of some numbers are not changed (for example, 2 and 3), while the positions of other numbers are changed (for example, 1 and 5).
```

**Example 2:**

```text
Input: nums = [5,1,1,2,0,0]
Output: [0,0,1,1,2,5]
Explanation: Note that the values of nums are not necessarily unique.
```

**Constraints:**

	- `1 <= nums.length <= 5 * 10^4`

	- `-5 * 10^4 <= nums[i] <= 5 * 10^4`

---
*Synced automatically with CodeSync on 2026-04-28.*
