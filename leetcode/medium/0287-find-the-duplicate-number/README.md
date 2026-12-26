# Find the Duplicate Number

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of integers `nums` containing `n + 1` integers where each integer is in the range `[1, n]` inclusive.

There is only **one repeated number** in `nums`, return *this repeated number*.

You must solve the problem **without** modifying the array `nums` and using only constant extra space.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,3,4,2,2]
Output: 2

```

 **Example 2:** 

```
Input: nums = [3,1,3,4,2]
Output: 3

```

 **Example 3:** 

```
Input: nums = [3,3,3,3,3]
Output: 3
```

 

 **Constraints:** 

- `1 <= n <= 105`
- `nums.length == n + 1`
- `1 <= nums[i] <= n`
- All the integers in `nums` appear only **once** except for **precisely one integer** which appears **two or more** times.

 

 **Follow up:** 

- How can we prove that at least one duplicate number must exist in `nums`?
- Can you solve the problem in linear runtime complexity?

## Solution

**Language:** Java  
**Runtime:** 22 ms (beats 28.91%)  
**Memory:** 91.2 MB (beats 18.82%)  
**Submitted:** 2026-12-26T19:12:46.399Z  

```java
class Solution {
    public int findDuplicate(int[] nums) {
    

        HashSet<Integer> set = new HashSet<>();
       for(int i=0;i<nums.length;i++){
        if(!set.contains(nums[i])){
            set.add(nums[i]);
        }else{
           
            return nums[i];
           
        }

       }
       return -1;
       
    }
}

// 1. use hashset for store duplicate no
// 2.  traverse
// 3.  we will check if no is not contains then add in the hashset
// 4. if no is contains then return that no

// find duplicate no
```

---

[View on LeetCode](https://leetcode.com/problems/find-the-duplicate-number/)