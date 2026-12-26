# Sort Colors

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an array `nums` with `n` objects colored red, white, or blue, sort them **in-place** so that objects of the same color are adjacent, with the colors in the order red, white, and blue.

We will use the integers 0, 1, and 2 to represent the color red, white, and blue, respectively.

You must solve this problem without using the library's sort function.

 

Original
Java
 **Example 1:** 

 **Input:** nums = [2,0,2,1,1,0]

 **Output:** [0,0,1,1,2,2]

 **Explanation:** 

The array has two 0s, two 1s, and two 2s. Sorting them in-place places all 0s first, then all 1s, then all 2s.

 **Example 2:** 

 **Input:** nums = [2,0,1]

 **Output:** [0,1,2]

 **Explanation:** 

The array has one each of 0, 1, and 2, arranged in-place in the order 0, 1, 2.

 

 **Constraints:** 

- `n == nums.length`
- `1 <= n <= 300`
- `nums[i]` is either 0, 1, or 2.

 

 **Follow up:**  Could you come up with a one-pass algorithm using only constant extra space?

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 12.34%)  
**Memory:** 43.1 MB (beats 18.35%)  
**Submitted:** 2026-12-26T19:43:42.169Z  

```java
class Solution {
    public void sortColors(int[] nums) {

        int n = nums.length;

        for(int i=0;i<n-1;i++){
            int min =i;
          for(int j=i+1;j<n;j++){
            if(nums[j] < nums[min]){
                min =j;
            }
          }
           int temp = nums[i];
            nums[i] = nums[min];
            nums[min] = temp;
        }
   
    }
}

// 1.traverse using two for loop
// 2. after first loop we declare min =j for finding min no one by one
// 3. then we apply swapping of logic
// 4. sort colors
```

---

[View on LeetCode](https://leetcode.com/problems/sort-colors/)