# [1805. Number of Different Integers in a String](https://leetcode.com/problems/number-of-different-integers-in-a-string/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `Hash Table` · `String`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 3 ms | - |
| Memory | 41.8 MB | - |

## Problem Statement

You are given a string `word` that consists of digits and lowercase English letters.

You will replace every non-digit character with a space. For example, `"a123bc34d8ef34"` will become `" 123  34 8  34"`. Notice that you are left with some integers that are separated by at least one space: `"123"`, `"34"`, `"8"`, and `"34"`.

Return *the number of **different** integers after performing the replacement operations on *`word`.

Two integers are considered different if their decimal representations **without any leading zeros** are different.

**Example 1:**

```text
Input: word = "a123bc34d8ef34"
Output: 3
Explanation: The three different integers are "123", "34", and "8". Notice that "34" is only counted once.
```

**Example 2:**

```text
Input: word = "leet1234code234"
Output: 2
```

**Example 3:**

```text
Input: word = "a1b01c001"
Output: 1
Explanation: The three integers "1", "01", and "001" all represent the same integer because
the leading zeros are ignored when comparing their decimal values.
```

**Constraints:**

	- `1 <= word.length <= 1000`

	- `word` consists of digits and lowercase English letters.

---
*Synced automatically with CodeSync on 2025-07-30.*
