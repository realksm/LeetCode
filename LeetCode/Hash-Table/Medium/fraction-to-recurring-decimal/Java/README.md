# [166. Fraction to Recurring Decimal](https://leetcode.com/problems/fraction-to-recurring-decimal/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `Hash Table` · `Math` · `String`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 2 ms | - |
| Memory | 40.9 MB | - |

## Problem Statement

Given two integers representing the `numerator` and `denominator` of a fraction, return *the fraction in string format*.

If the fractional part is repeating, enclose the repeating part in parentheses

If multiple answers are possible, return **any of them**.

It is **guaranteed** that the length of the answer string is less than `10^4` for all the given inputs.

**Note** that if the fraction can be represented as a *finite length string*, you **must** return it.

**Example 1:**

```text
Input: numerator = 1, denominator = 2
Output: "0.5"
```

**Example 2:**

```text
Input: numerator = 2, denominator = 1
Output: "2"
```

**Example 3:**

```text
Input: numerator = 4, denominator = 333
Output: "0.(012)"
```

**Constraints:**

	- `-2^31 <= numerator, denominator <= 2^31 - 1`

	- `denominator != 0`

---
*Synced automatically with CodeSync on 2025-09-24.*
