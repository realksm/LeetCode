# [2264. Largest 3-Same-Digit Number in String](https://leetcode.com/problems/largest-3-same-digit-number-in-string/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `String`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 1 ms | - |
| Memory | 42.2 MB | - |

## Problem Statement

You are given a string `num` representing a large integer. An integer is **good** if it meets the following conditions:

	- It is a **substring** of `num` with length `3`.

	- It consists of only one unique digit.

Return *the **maximum good **integer as a **string** or an empty string *`""`* if no such integer exists*.

Note:

	- A **substring** is a contiguous sequence of characters within a string.

	- There may be **leading zeroes** in `num` or a good integer.

**Example 1:**

```text
Input: num = "6777133339"
Output: "777"
Explanation: There are two distinct good integers: "777" and "333".
"777" is the largest, so we return "777".
```

**Example 2:**

```text
Input: num = "2300019"
Output: "000"
Explanation: "000" is the only good integer.
```

**Example 3:**

```text
Input: num = "42352338"
Output: ""
Explanation: No substring of length 3 consists of only one unique digit. Therefore, there are no good integers.
```

**Constraints:**

	- `3 <= num.length <= 1000`

	- `num` only consists of digits.

---
*Synced automatically with CodeSync on 2025-08-14.*
