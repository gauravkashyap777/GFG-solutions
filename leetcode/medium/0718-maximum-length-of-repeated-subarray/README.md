# Maximum Length of Repeated Subarray

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two integer arrays `nums1` and `nums2`, return  *the maximum length of a subarray that appears in  **both**  arrays*.

 

Original
Java
 **Example 1:** 

```
Input: nums1 = [1,2,3,2,1], nums2 = [3,2,1,4,7]
Output: 3
Explanation: The repeated subarray with maximum length is [3,2,1].

```

 **Example 2:** 

```
Input: nums1 = [0,0,0,0,0], nums2 = [0,0,0,0,0]
Output: 5
Explanation: The repeated subarray with maximum length is [0,0,0,0,0].

```

 

 **Constraints:** 

- 1 <= nums1.length, nums2.length <= 1000
- 0 <= nums1[i], nums2[i] <= 100

## Solution

**Language:** Java  
**Runtime:** 1520 ms (beats 5.15%)  
**Memory:** 44.7 MB (beats 94.38%)  
**Submitted:** 2026-12-01T13:14:12.355Z  

```java
class Solution {
    public int findLength(int[] nums1, int[] nums2) {

        
        int max = 0;
       // int count =0;
        for (int i = 0; i < nums1.length; i++) {
            
            for (int j = 0; j < nums2.length; j++) {
                int count =0;
                while(i+count < nums1.length && 
                       j+count < nums2.length &&
                         nums1[i+count] == nums2[j+count] ){
                
                    count++;
                         }
                
                if (count > max) {
                    max = count;
                }

            }
        }
        return max;
    }
}

//  traverse using two loops
//  according to me check like nums1[i] != nums2[j]  then  count =0;
//  if found then both will be increase
// also  count
//  if count > max then return max
//  return max
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-length-of-repeated-subarray/)