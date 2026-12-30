# [3136. Valid Word](https://leetcode.com/problems/valid-word/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `String`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 1 ms | - |
| Memory | 42.2 MB | - |

## Problem Statement

A word is considered **valid** if:

	- It contains a **minimum** of 3 characters.

	- It contains only digits (0-9), and English letters (uppercase and lowercase).

	- It includes **at least** one **vowel**.

	- It includes **at least** one **consonant**.

You are given a string `word`.

Return `true` if `word` is valid, otherwise, return `false`.

**Notes:**

	- `'a'`, `'e'`, `'i'`, `'o'`, `'u'`, and their uppercases are **vowels**.

	- A **consonant** is an English letter that is not a vowel.

**Example 1:**

**Input:** word = "234Adas"

**Output:** true

**Explanation:**

This word satisfies the conditions.

**Example 2:**

**Input:** word = "b3"

**Output:** false

**Explanation:**

The length of this word is fewer than 3, and does not have a vowel.

**Example 3:**

**Input:** word = "a3$e"

**Output:** false

**Explanation:**

This word contains a `'$'` character and does not have a consonant.

**Constraints:**

	- `1 <= word.length <= 20`

	- `word` consists of English uppercase and lowercase letters, digits, `'@'`, `'#'`, and `'$'`.

---
*Synced automatically with CodeSync on 2025-09-14.*
