# [238. Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `Array` · `Prefix Sum`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 2 ms | Beats 95.58% |
| Memory | 72.3 MB | Beats 7.48% |

## Problem Statement

Given an integer array `nums`, return *an array* `answer` *such that* `answer[i]` *is equal to the product of all the elements of* `nums` *except* `nums[i]`.

The product of any prefix or suffix of `nums` is **guaranteed** to fit in a **32-bit** integer.

You must write an algorithm that runs in `O(n)` time and without using the division operation.

**Example 1:**

```text
Input: nums = [1,2,3,4]
Output: [24,12,8,6]
```

**Example 2:**

```text
Input: nums = [-1,1,0,-3,3]
Output: [0,0,9,0,0]
```

**Constraints:**

	- `2 <= nums.length <= 10^5`

	- `-30 <= nums[i] <= 30`

	- The input is generated such that `answer[i]` is **guaranteed** to fit in a **32-bit** integer.

**Follow up:** Can you solve the problem in `O(1)` extra space complexity? (The output array **does not** count as extra space for space complexity analysis.)

---
*Synced automatically with CodeSync on 2026-04-29.*
