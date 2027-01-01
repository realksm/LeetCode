# [Kadane's Algorithm](https://takeuforward.org/practice/dsa/kadane's-algorithm)

![Platform](https://img.shields.io/badge/Platform-TakeUForward-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Unrated-64748b?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 0.793 | - |
| Memory | 114.82 KiB | - |

## Problem Statement

# Kadane's Algorithm

Core

HintsCompanies

Given an integer array **nums**, find the subarray with the largest sum and return the sum of the elements present in that subarray.

A subarray is a contiguous non-empty sequence of elements within an array.

### Example 1:

**Input**: nums = [2, 3, 5, -2, 7, -4]

**Output**: 15

**Explanation**:

The subarray from index 0 to index 4 has the largest sum = 15

### Example 2:

**Input**: nums = [-2, -3, -7, -2, -10, -4]

**Output**: -2

**Explanation**:

The element on index 0 or index 3 make up the largest sum when taken as a subarray

### Now Your Turn!

Pick the correct output for the given input

**Input**: nums = [-1, 2, 3, -1, 2, -6, 5]

5786

Still unsure what the problem is asking ?

Let’s go through a few more examples, step by step, to make it clearer.

Explain problem

### Constraints:

- 1 <= nums.length <= 10^5
- -10^4 <= nums[i] <= 10^4

### Hints

### Hint 1

"Maintain two variables: currentMax: Tracks the maximum sum ending at the current index. globalMax: Stores the maximum sum seen so far."

### Hint 2

### Frequently Occurring Doubts

### Why use Kadane’s algorithm instead of nested loops?

### Interview Follow-up Questions

### How would you generalize this to find the largest subarray sum for 2D arrays (matrices)?

### How would you modify Kadane’s algorithm to return the actual subarray?

### Fun Facts

### Fun Fact 1

### Fun Fact 2

Similar Problems

[Maximum Product Subarray in an Array
](/practice/dsa/maximum-product-subarray-in-an-array)[
Maximum Subarray Sum After One Operation
](/practice/dsa/maximum-subarray-sum-after-one-operation)[
Maximum Alternating Subarray Sum
](/practice/dsa/maximum-alternating-subarray-sum)[
Maximum Average Subarray II
](/practice/dsa/maximum-average-subarray-ii)

BruteBetterOptimalFollow-Up

DSA

## Kadane's Algorithm

Brute approach

![Problem diagram](/images/striver-thumbnail.png?dpl=7a2977ee-c276-4010-a7ed-fb91df0a65b7)

19 MIN

### **Intuition **

The idea is to find out all the subarrays of the given array and while finding out the subarray calculate the sum of all the elements of that particular subarray. Finally, find out the maximum sum among them and that will be the result.

### **Approach **

- Iterate in the array lets say i, this variable will select every possible starting index of the subarray. The possible starting indices can vary from index 0 to index n-1(n = size of the array).

- Inside the loop, run another loop(say j) that will signify the ending index of the subarray. For every subarray starting from the index i, the possible ending index can vary from index i to n-1(n = size of the array).

- After that for each subarray starting from index i and ending at index j, iterate again to calculate the sum of all the elements(of that particular subarray). Use a max variable to store the maximum sum so far and finally, return the max variable.

### Dry run:

### Example 1

![Maximum Subarray Sum](https://static.takeuforward.org/content/1790241347_xWs5XAxL.webp)

Maximum Subarray Sum

### Example 2

![Maximum Subarray Sum](https://static.takeuforward.org/content/1790241352_BrM3a1N4.webp)

Maximum Subarray Sum

C++Java

PythonJavaScriptC#Go

1`import java.util.*;`

2``

3`class Solution {`

4`    // Function to find maximum sum of subarrays`

5`    public int maxSubArray(int[] nums) {`

6`        `

7`        /* Initialize maximum sum with `

8`        the smallest possible integer*/`

9`        int maxi = Integer.MIN_VALUE; `

10``

11`        // Iterate over each starting index of subarrays`

12`        for (int i = 0; i < nums.length; i++) {`

13`            `

14`            /* Iterate over each ending index`

15`            of subarrays starting from i*/`

16`            for (int j = i; j < nums.length; j++) {`

17`                `

18`                // Variable to store the sum of the current subarray`

19`                int sum = 0; `

20``

21`                // Calculate the sum of subarray nums[i...j]`

22`                for (int k = i; k <= j; k++) {`

23`                    sum += nums[k];`

24`                }`

25``

26`                /* Update maxi with the maximum of its current `

27`                value and the sum of the current subarray*/`

28`                maxi = Math.max(maxi, sum);`

29`                `

30`            }`

31`        }`

32`        `

33`        // Return the maximum subarray sum found`

34`        return maxi; `

35`    }`

36`}`

37``

38`class Main {`

39`    public static void main(String[] args) {`

40`        int[] arr = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };`

41`        `

42`        // create an instance of Solution class`

43`        Solution sol = new Solution();`

44`        `

45`        int maxSum = sol.maxSubArray(arr);`

46`        `

47`        // Print the max subarray sum`

48`        System.out.println("The maximum subarray sum is: " + maxSum);`

49`    }`

50`}`

### **Complexity Analysis **

**Time Complexity: **O(N^3),  where N is the size of the array. Using three nested loops, each running approximately N times.

**Space Complexity: **  O(1) no extra space used.

## All Submissions

NameStatusLanguageActionsSubmission-155s ago

Compilation ErrorJava

Share your solution to help others learn and grow...Most upvoted

SUsudhirjc9

### Just a thought

7
2
PUPratima Upadhyay

### O(N) solution O(1) space actual Kadane's algorithm C++

5
9
VAvennela ankam

### Java Solution using Kadane approach

2
0
MGMoganti Geetha Varshini

### Kadanes

2
0
SPsathwik pothamsetty

### simple optimal solution (java)

2
0
AWA Waseem Hussain

### Kandenes algo easy approach

1
0
SVSaurabh Vishwakarma

### Maximum Subarray(Kadane's algorithm)

- Arithmetic / Rule Evaluation

1
0
NSNishant Singh

### Sum until is fine else fall back to 0.

1
0
KPKavana. P. G.

### Maximum sub array

1
0
SKSHUBHAM KARMVEER

### Optimal Approaach 0(n) - Kadane's Algorithm

1
0

-
- 1
- 2
- 3
-
- 23
-

---
*Synced automatically with CodeSync on 2027-01-01.*
