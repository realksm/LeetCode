# [3 Sum](https://takeuforward.org/practice/dsa/3-sum)

![Platform](https://img.shields.io/badge/Platform-TakeUForward-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Unrated-64748b?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 0.13 | - |
| Memory | 72.45 KiB | - |

## Problem Statement

# 3 Sum

Core

HintsCompanies

Given an integer array **nums**. Return all triplets such that:

- i != j, i != k, and j != k

- nums[i] + nums[j] + nums[k] == 0.

Notice that the solution set must not contain duplicate triplets. One element can be a part of multiple triplets. The output and the triplets can be returned in any order.

### Example 1:

**Input**: nums = [2, -2, 0, 3, -3, 5]

**Output**: [[-2, 0, 2], [-3, -2, 5], [-3, 0, 3]]

**Explanation**:

nums[1] + nums[2] + nums[0] = 0

nums[4] + nums[1] + nums[5] = 0

nums[4] + nums[2] + nums[3] = 0

### Example 2:

**Input**: nums = [2, -1, -1, 3, -1]

**Output**: [[-1, -1, 2]]

**Explanation**:

nums[1] + nums[2] + nums[0] = 0

Note that we have used two -1s as they are separate elements with different indexes

But we have not used the -1 at index 4 as that would create a duplicate triplet

### Now Your Turn!

Pick the correct output for the given input

**Input**: nums = [8, -6, 5, 4]

(Give answer with the output and triplets sorted in ascending order)

[][[]][-6, 5, 4][[8, 5, 4]]

Still unsure what the problem is asking ?

Let’s go through a few more examples, step by step, to make it clearer.

Explain problem

### Constraints:

- 1 <= nums.length <= 3000
- -10^4 <= nums[i] <= 10^4

### Hints

### Hint 1

### Hint 2

### Frequently Occurring Doubts

### How do we avoid duplicate triplets?

### Why sort the array?

### Interview Follow-up Questions

###  What if the input array is unsorted?

### How would you modify the algorithm to find all unique triplets with a sum equal to a different target?

Similar Problems

[4 Sum
](/practice/dsa/4-sum)[
3Sum Smaller
](/practice/dsa/3sum-smaller)[
Two Sum Less Than K
](/practice/dsa/two-sum-less-than-k)[
Two Sum
](/practice/dsa/two-sum)[
Count Pairs in Two Arrays
](/practice/dsa/count-pairs-in-two-arrays)

---
*Synced automatically with CodeSync on 2027-01-02.*
