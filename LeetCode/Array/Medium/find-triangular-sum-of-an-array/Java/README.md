# [2221. Find Triangular Sum of an Array](https://leetcode.com/problems/find-triangular-sum-of-an-array/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `Array` · `Math` · `Simulation` · `Combinatorics` · `Number Theory`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 41 ms | - |
| Memory | 45.4 MB | - |

## Problem Statement

You are given a **0-indexed** integer array `nums`, where `nums[i]` is a digit between `0` and `9` (**inclusive**).

The **triangular sum** of `nums` is the value of the only element present in `nums` after the following process terminates:

	- Let `nums` comprise of `n` elements. If `n == 1`, **end** the process. Otherwise, **create** a new **0-indexed** integer array `newNums` of length `n - 1`.

	- For each index `i`, where `0 <= i < n - 1`, **assign** the value of `newNums[i]` as `(nums[i] + nums[i+1]) % 10`, where `%` denotes modulo operator.

	- **Replace** the array `nums` with `newNums`.

	- **Repeat** the entire process starting from step 1.

Return *the triangular sum of* `nums`.

**Example 1:**

![Problem diagram](https://assets.leetcode.com/uploads/2022/02/22/ex1drawio.png)

```text
Input: nums = [1,2,3,4,5]
Output: 8
Explanation:
The above diagram depicts the process from which we obtain the triangular sum of the array.
```

**Example 2:**

```text
Input: nums = [5]
Output: 5
Explanation:
Since there is only one element in nums, the triangular sum is the value of that element itself.
```

**Constraints:**

	- `1 <= nums.length <= 1000`

	- `0 <= nums[i] <= 9`

---
*Synced automatically with CodeSync on 2025-09-30.*
