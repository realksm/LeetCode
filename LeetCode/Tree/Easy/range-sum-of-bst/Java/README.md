# [938. Range Sum of BST](https://leetcode.com/problems/range-sum-of-bst/)

![Platform](https://img.shields.io/badge/Platform-LeetCode-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

**Topics:** `Tree` · `Depth-First Search` · `Binary Search Tree` · `Binary Tree`

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 0 ms | - |
| Memory | 51.8 MB | - |

## Problem Statement

Given the `root` node of a binary search tree and two integers `low` and `high`, return *the sum of values of all nodes with a value in the **inclusive** range *`[low, high]`.

**Example 1:**

![Problem diagram](https://assets.leetcode.com/uploads/2020/11/05/bst1.jpg)

```text
Input: root = [10,5,15,3,7,null,18], low = 7, high = 15
Output: 32
Explanation: Nodes 7, 10, and 15 are in the range [7, 15]. 7 + 10 + 15 = 32.
```

**Example 2:**

![Problem diagram](https://assets.leetcode.com/uploads/2020/11/05/bst2.jpg)

```text
Input: root = [10,5,15,3,7,13,18,1,null,6], low = 6, high = 10
Output: 23
Explanation: Nodes 6, 7, and 10 are in the range [6, 10]. 6 + 7 + 10 = 23.
```

**Constraints:**

	- The number of nodes in the tree is in the range `[1, 2 * 10^4]`.

	- `1 <= Node.val <= 10^5`

	- `1 <= low <= high <= 10^5`

	- All `Node.val` are **unique**.

---
*Synced automatically with CodeSync on 2025-08-02.*
