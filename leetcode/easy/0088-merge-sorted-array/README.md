# Merge Sorted Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given two integer arrays `nums1` and `nums2`, sorted in **non-decreasing order**, and two integers `m` and `n`, representing the number of elements in `nums1` and `nums2` respectively.

 **Merge** `nums1` and `nums2` into a single array sorted in **non-decreasing order**.

The final sorted array should not be returned by the function, but instead be *stored inside the array* `nums1`. To accommodate this, `nums1` has a length of `m + n`, where the first `m` elements denote the elements that should be merged, and the last `n` elements are set to `0` and should be ignored. `nums2` has a length of `n`.

 

Original
Java
 **Example 1:** 

```
Input: nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
Output: [1,2,2,3,5,6]
Explanation: The arrays we are merging are [1,2,3] and [2,5,6].
The result of the merge is [1,2,2,3,5,6] with the underlined elements coming from nums1.

```

 **Example 2:** 

```
Input: nums1 = [1], m = 1, nums2 = [], n = 0
Output: [1]
Explanation: The arrays we are merging are [1] and [].
The result of the merge is [1].

```

 **Example 3:** 

```
Input: nums1 = [0], m = 0, nums2 = [1], n = 1
Output: [1]
Explanation: The arrays we are merging are [] and [1].
The result of the merge is [1].
Note that because m = 0, there are no elements in nums1. The 0 is only there to ensure the merge result can fit in nums1.

```

 

 **Constraints:** 

- `nums1.length == m + n`
- `nums2.length == n`
- `0 <= m, n <= 200`
- `1 <= m + n <= 200`
- `-109 <= nums1[i], nums2[j] <= 109`

 

 **Follow up:** Can you come up with an algorithm that runs in `O(m + n)` time?

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 43.6 MB (beats 15.60%)  
**Submitted:** 2026-12-20T17:31:22.176Z  

```java
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {


    // //  Arrays.sort(nums1);
    //  // Arrays.sort(nums2);

    //   ArrayList<Integer> ans = new ArrayList<>();

    //  // int [][] arr = new int[m][n];
    //   for(int i=0;i<m;i++){
    //     for(int j=0;j<n;j++){
    //         ans.add(nums1[i]);
    //         ans.add(nums2[j]);
    //     }
    //   } 
         
         int i = 0;
         int j = 0;
         int index =0;
      int[] arr = new int[m+n];

         while(i < m && j< n){
           
           if(nums1[i]<nums2[j]){
               arr[index] = nums1[i];
               i++;
           }else{
              arr[index] = nums2[j];
              j++;
           }
           index++;

            
         }

         while(i < m){
            arr[index] = nums1[i];
            i++;
            index++;

         }
         while(j<n){
            arr[index] = nums2[j];
            j++;
            index++;
         }
         for(int k=0;k<m+n;k++){
            nums1[k] = arr[k];
         }

    }
} 



   // sort num1 and num2
   // take a arraylist for store duplicate number
   // traverse using two loops
   // and store in the ans 
```

---

[View on LeetCode](https://leetcode.com/problems/merge-sorted-array/)