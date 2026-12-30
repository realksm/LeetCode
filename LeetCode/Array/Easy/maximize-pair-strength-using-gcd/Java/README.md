# [4010. Maximize Pair Strength Using GCD](https://leetcode.com/problems/maximize-pair-strength-using-gcd/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `Array` · `Math` · `Enumeration` · `Number Theory`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 957 ms | Beats 66.40% |
| Memory | 47 MB | Beats 5.14% |

## Problem Statement

You are given an integer array `nums`.

Choose exactly one pair of distinct indices `i` and `j`. The strength of the pair is defined as `(nums[i] * nums[j]) / gcd(nums[i], nums[j])^2`.

Return the maximum strength over all possible pairs.

**Example 1:**

**Input:** nums = [2,3,5]

**Output:** 15

**Explanation:**

Choosing `i = 1` and `j = 2` gives strength `(3 * 5) / gcd(3, 5)^2 = 15 / 1 = 15`, which is the maximum over all pairs.

**Example 2:**

**Input:** nums = [4,6,8]

**Output:** 12

**Explanation:**

Choosing `i = 1` and `j = 2` gives strength `(6 * 8) / gcd(6, 8)^2 = 48 / 4 = 12`, which is the maximum over all pairs.

**Example 3:**

**Input:** nums = [3,3]

**Output:** 1

**Explanation:**

Choosing `i = 0` and `j = 1` gives strength `(3 * 3) / gcd(3, 3)^2 = 9 / 9 = 1`, the maximum over all pairs.

**Constraints:**

	- `2 <= nums.length <= 2000`

	- `1 <= nums[i] <= 10^5`

---
*Synced automatically with CodeSync on 2026-08-06.*
