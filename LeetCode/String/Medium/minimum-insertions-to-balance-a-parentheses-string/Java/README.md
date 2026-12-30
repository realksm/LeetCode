# [1541. Minimum Insertions to Balance a Parentheses String](https://leetcode.com/problems/minimum-insertions-to-balance-a-parentheses-string/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `String` · `Stack` · `Greedy` · `Bracket Sequences`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 9 ms | Beats 88.00% |
| Memory | 47.3 MB | Beats 11.69% |

## Problem Statement

You are given a parentheses string `s` containing only the characters `'('` and `')'`. A parentheses string is **balanced** if it can be formed using the following rules:

	- The empty string is balanced.

	- If `A` is balanced, then `'('` + `A` + `'))'` is balanced.

	- If `A` and `B` are balanced, then their concatenation is balanced.

In other words, every left parenthesis `'('` must have a corresponding pair of two consecutive right parentheses `'))'` that comes after it, and every right parenthesis must belong to exactly one such matching pair.

For example, `"())"`, `"())(())))"` and `"(())())))"` are balanced, while `")()"`, `"()))"` and `"(()))"` are not balanced.

You can insert the characters `'('` and `')'` at any position of the string to balance it if needed.

Return the **minimum** number of insertions needed to make `s` balanced.

**Example 1:**

**Input:** s = "(()))"

**Output:** 1

**Explanation:**

The second `'('` is matched with two consecutive `')'`, but the first `'('` has only one matching `')'`. We need to insert one more `')'` at the end to make the string `"(())))"`, which is balanced.

**Example 2:**

**Input:** s = "())"

**Output:** 0

**Explanation:**

The string is already balanced because its `'('` is followed by two consecutive `')'`, and both right parentheses belong to that matching pair.

**Example 3:**

**Input:** s = "))())("

**Output:** 3

**Explanation:**

Insert `'('` at the beginning to match the first `'))'`, and insert `'))'` at the end to match the last `'('`. Three insertions are needed in total.

**Constraints:**

	- `1 <= s.length <= 10^5`

	- `s` consists of `'('` and `')'` only.

---
*Synced automatically with CodeSync on 2026-10-09.*
