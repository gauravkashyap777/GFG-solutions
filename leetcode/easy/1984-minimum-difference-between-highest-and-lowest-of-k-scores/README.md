# Minimum Difference Between Highest and Lowest of K Scores

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given a **0-indexed** integer array `nums`, where `nums[i]` represents the score of the `ith` student. You are also given an integer `k`.

Pick the scores of any `k` students from the array so that the **difference** between the **highest** and the **lowest** of the `k` scores is **minimized**.

Return *the **minimum** possible difference*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [90], k = 1
Output: 0
Explanation: There is one way to pick score(s) of one student:
- [90]. The difference between the highest and lowest score is 90 - 90 = 0.
The minimum possible difference is 0.

```

 **Example 2:** 

```
Input: nums = [9,4,1,7], k = 2
Output: 2
Explanation: There are six ways to pick score(s) of two students:
- [9,4,1,7]. The difference between the highest and lowest score is 9 - 4 = 5.
- [9,4,1,7]. The difference between the highest and lowest score is 9 - 1 = 8.
- [9,4,1,7]. The difference between the highest and lowest score is 9 - 7 = 2.
- [9,4,1,7]. The difference between the highest and lowest score is 4 - 1 = 3.
- [9,4,1,7]. The difference between the highest and lowest score is 7 - 4 = 3.
- [9,4,1,7]. The difference between the highest and lowest score is 7 - 1 = 6.
The minimum possible difference is 2.
```

 

 **Constraints:** 

- `1 <= k <= nums.length <= 1000`
- `0 <= nums[i] <= 105`

## Solution

**Language:** Java  
**Runtime:** 8 ms (beats 95.73%)  
**Memory:** 46.2 MB (beats 69.81%)  
**Submitted:** 2026-12-25T09:30:50.632Z  

```java
class Solution {
    public int minimumDifference(int[] nums, int k) {

        int n = nums.length;

        
        Arrays.sort(nums);
        int min = Integer.MAX_VALUE;

        for(int i=0;i<= n-k;i++){
            int diffn = nums[i+k-1] - nums[i];
            min = Math.min(min,diffn);
        }
        return min;
    }
}


```

---

[View on LeetCode](https://leetcode.com/problems/minimum-difference-between-highest-and-lowest-of-k-scores/)