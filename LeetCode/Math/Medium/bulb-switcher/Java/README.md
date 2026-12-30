# [319. Bulb Switcher](https://leetcode.com/problems/bulb-switcher/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `Math` · `Brainteaser`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 0 ms | Beats 100.00% |
| Memory | 41.3 MB | Beats 89.59% |

## Problem Statement

There are `n` bulbs that are initially off. You first turn on all the bulbs, then you turn off every second bulb.

On the third round, you toggle every third bulb (turning on if it's off or turning off if it's on). For the `i^th` round, you toggle every `i` bulb. For the `n^th` round, you only toggle the last bulb.

Return *the number of bulbs that are on after `n` rounds*.

**Example 1:**

![Problem diagram](https://assets.leetcode.com/uploads/2020/11/05/bulb.jpg)

```text
Input: n = 3
Output: 1
Explanation: At first, the three bulbs are [off, off, off].
After the first round, the three bulbs are [on, on, on].
After the second round, the three bulbs are [on, off, on].
After the third round, the three bulbs are [on, off, off].
So you should return 1 because there is only one bulb is on.
```

**Example 2:**

```text
Input: n = 0
Output: 0
```

**Example 3:**

```text
Input: n = 1
Output: 1
```

**Constraints:**

	- `0 <= n <= 10^9`

---
*Synced automatically with CodeSync on 2026-12-24.*
