# [Majority Element-I](https://takeuforward.org/practice/dsa/majority-element-i)

![Platform](https://img.shields.io/badge/Platform-TakeUForward-1f2937?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Unrated-64748b?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-3b82f6?style=flat-square)

## Submission Stats

| Metric | Value | Percentile |
| --- | --- | --- |
| Runtime | 1.044 | - |
| Memory | 290.32 KiB | - |

## Problem Statement

# Majority Element-I

Core

HintsCompanies

Given an integer array **nums** of size **n**, return the majority element of the array.

The majority element of an array is an element that appears more than n/2 times in the array. The array is guaranteed to have a majority element.

### Example 1:

**Input**: nums = [7, 0, 0, 1, 7, 7, 2, 7, 7]

**Output**: 7

**Explanation**:

The number 7 appears 5 times in the 9 sized array

### Example 2:

**Input**: nums = [1, 1, 1, 2, 1, 2]

**Output**: 1

**Explanation**:

The number 1 appears 4 times in the 6 sized array

### Now Your Turn!

Pick the correct output for the given input

**Input**: nums = [-1, -1, -1, -1]

01-14

Still unsure what the problem is asking ?

Let’s go through a few more examples, step by step, to make it clearer.

Explain problem

### Constraints:

- n == nums.length.
- 1 <= n <= 10^5
- -10^4 <= nums[i] <= 10^4
- One value appears more than n/2 times.

### Hints

### Hint 1

### Hint 2

### Frequently Occurring Doubts

### Why does the Boyer-Moore algorithm work?

### Why does sorting work?

### Interview Follow-up Questions

### How would you modify this to find all elements appearing more than n/3 times?

### Can this problem be solved using bitwise operations?

### Fun Facts

### Fun Fact 1

### Fun Fact 2

Similar Problems

[Majority Element-II
](/practice/dsa/majority-element-ii)[
Check If a Number Is a Majority Element in a Sorted Array
](/practice/dsa/check-if-a-number-is-a-majority-element-in-a-sorted-array)[
Highest Occurring Element in an Array
](/practice/dsa/highest-occurring-element-in-an-array)[
Second Highest Occurring Element
](/practice/dsa/second-highest-occurring-element)[
Counting Frequencies of Array Elements
](/practice/dsa/counting-frequencies-of-array-elements)

BruteBetterOptimal

DSA

## Majority Element-I

Brute approach

![Problem diagram](/images/striver-thumbnail.png?dpl=7a2977ee-c276-4010-a7ed-fb91df0a65b7)

17 MIN

### **Intuition **

Naive way is to count the occurrences of each element. The element which will have count greater than half the array size will be the majority element.

### **Approach **

- Iterate in the array to select the elements of the array one by one. Now, for each element, run another loop and count its occurrence in the given array.

- If any element occurs more than the floor of (N/2), simply return it.

### **Dry Run:**

### Example 1

![Majority Element-I - Brute](https://static.takeuforward.org/content/1784376899_Fjfd70Mu.webp)

Majority Element-I - Brute

### Example 2

![Majority Element-I - Brute](https://static.takeuforward.org/content/1785142952_zqQAk4B5.webp)

Majority Element-I - Brute

C++Java

PythonJavaScriptC#Go

1`import java.util.*;`

2``

3`class Solution {`

4`    // Function to find the majority element in an array`

5`    public int majorityElement(int[] nums) {`

6`        `

7`        // Size of the given array`

8`        int n = nums.length;`

9`        `

10`        // Iterate through each element of the array`

11`        for (int i = 0; i < n; i++) {`

12`            `

13`            // Counter to count occurrences of nums[i]`

14`            int cnt = 0; `

15`            `

16`            // Count the frequency of nums[i] in the array`

17`            for (int j = 0; j < n; j++) {`

18`                if (nums[j] == nums[i]) {`

19`                    cnt++;`

20`                }`

21`            }`

22`            `

23`            // Check if frequency of nums[i] is greater than n/2`

24`            if (cnt > (n / 2)) {`

25`                // Return the majority element`

26`                return nums[i]; `

27`            }`

28`        }`

29`        `

30`        // Return -1 if no majority element is found`

31`        return -1; `

32`    }`

33``

34`    public static void main(String[] args) {`

35`        int[] arr = {2, 2, 1, 1, 1, 2, 2};`

36`        `

37`        // Create an instance of Solution class`

38`        Solution sol = new Solution();`

39` `

40`        int ans = sol.majorityElement(arr);`

41`        `

42`        // Print the majority element found`

43`        System.out.println("The majority element is: " + ans);`

44`    }`

45`}`

### **Complexity Analysis **

**Time Complexity: ** O(N^2), for nested for loops used, where N is the size of the array

**Space Complexity: **   O(1) as no extra space is used.

---
*Synced automatically with CodeSync on 2027-01-01.*
