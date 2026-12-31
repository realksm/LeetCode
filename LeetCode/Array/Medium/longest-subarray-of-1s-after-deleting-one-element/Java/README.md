# [1493. Longest Subarray of 1's After Deleting One Element](https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `Array` · `Dynamic Programming` · `Sliding Window`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 3 ms | - |
| Memory | 57.2 MB | - |

## Problem Statement

You are given a binary array `nums`, you should delete **one** element from it.

Return the size of the **longest non-empty subarray** containing only 1's in the resulting array. Return 0 if there is no such **subarray**.

**Example 1:**

```text
Input: nums = [1,1,0,1]
Output: 3
Explanation: After deleting the number in position 2, [1,1,1] contains 3 numbers with value of 1's.
```

**Example 2:**

```text
Input: nums = [0,1,1,1,0,1,1,0,1]
Output: 5
Explanation: After deleting the number in position 4, the longest subarray with value of 1's is [1,1,1,1,1].
```

**Example 3:**

```text
Input: nums = [1,1,1]
Output: 2
Explanation: You must delete one element.
```

**Constraints:**

	- `1 <= nums.length <= 10^5`

	- `nums[i]` is either 0 or 1.

---
*Synced automatically with CodeSync on 2025-08-24.*
