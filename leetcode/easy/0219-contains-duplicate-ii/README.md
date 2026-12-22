# Contains Duplicate II

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer array `nums` and an integer `k`, return `true` *if there are two **distinct indices*** `i` *and* `j` *in the array such that* `nums[i] == nums[j]` *and* `abs(i - j) <= k`.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,2,3,1], k = 3
Output: true

```

 **Example 2:** 

```
Input: nums = [1,0,1,1], k = 1
Output: true

```

 **Example 3:** 

```
Input: nums = [1,2,3,1,2,3], k = 2
Output: false

```

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `-109 <= nums[i] <= 109`
- `0 <= k <= 105`

## Solution

**Language:** Java  
**Runtime:** 30 ms (beats 83.13%)  
**Memory:** 124.4 MB (beats 15.26%)  
**Submitted:** 2026-12-22T10:50:04.146Z  

```java
class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {



        // for(int i=0;i<nums.length;i++){

        //     if(nums[i] == k){
        //         return true;
        //     }
        // }
        // return false;


        // int i=0;
        // int j=nums.length-1;

        //  while(i<j){

        //     if(nums[i] == nums[j] && Math.abs(i-j) <= k ){
        //          return true;
        //     }
        //        i++;
        //        j--;
        //  }
        //  return false;

           

           HashMap<Integer,Integer> map = new HashMap<>();
            // int index =0;
             for(int i=0;i<nums.length;i++){
                    if(map.containsKey(nums[i])){
                            int idx = map.get(nums[i]);

                            if(Math.abs(i-idx) <=k){
                                return true;
                            }

                    }
                       
                        map.put(nums[i],i);
                    
           }

           return false;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/contains-duplicate-ii/)