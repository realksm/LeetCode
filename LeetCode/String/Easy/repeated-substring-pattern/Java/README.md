# [459. Repeated Substring Pattern](https://leetcode.com/problems/repeated-substring-pattern/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `String` · `String Matching` · `Z Algorithm` · `Knuth–Morris–Pratt Algorithm`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 75 ms | - |
| Memory | 45.1 MB | - |

## Problem Statement

Given a string `s`, check if it can be constructed by taking a substring of it and appending multiple copies of the substring together.

**Example 1:**

```text
Input: s = "abab"
Output: true
Explanation: It is the substring "ab" twice.
```

**Example 2:**

```text
Input: s = "aba"
Output: false
```

**Example 3:**

```text
Input: s = "abcabcabcabc"
Output: true
Explanation: It is the substring "abc" four times or the substring "abcabc" twice.
```

**Constraints:**

	- `1 <= s.length <= 10^4`

	- `s` consists of lowercase English letters.

---
*Synced automatically with CodeSync on 2025-08-04.*
