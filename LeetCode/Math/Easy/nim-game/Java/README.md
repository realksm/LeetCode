# [292. Nim Game](https://leetcode.com/problems/nim-game/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `Math` · `Brainteaser` · `Minimax` · `Game Theory` · `Nim Game` · `Impartial Game`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 0 ms | - |
| Memory | 40.1 MB | - |

## Problem Statement

You are playing the following Nim Game with your friend:

	- Initially, there is a heap of stones on the table.

	- You and your friend will alternate taking turns, and **you go first**.

	- On each turn, the person whose turn it is will remove 1 to 3 stones from the heap.

	- The one who removes the last stone is the winner.

Given `n`, the number of stones in the heap, return `true`* if you can win the game assuming both you and your friend play optimally, otherwise return *`false`.

**Example 1:**

```text
Input: n = 4
Output: false
Explanation: These are the possible outcomes:
1. You remove 1 stone. Your friend removes 3 stones, including the last stone. Your friend wins.
2. You remove 2 stones. Your friend removes 2 stones, including the last stone. Your friend wins.
3. You remove 3 stones. Your friend removes the last stone. Your friend wins.
In all outcomes, your friend wins.
```

**Example 2:**

```text
Input: n = 1
Output: true
```

**Example 3:**

```text
Input: n = 2
Output: true
```

**Constraints:**

	- `1 <= n <= 2^31 - 1`

---
*Synced automatically with CodeSync on 2025-07-31.*
