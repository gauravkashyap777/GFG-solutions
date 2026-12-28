# Minimum Recolors to Get K Consecutive Black Blocks

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given a **0-indexed** string `blocks` of length `n`, where `blocks[i]` is either `'W'` or `'B'`, representing the color of the `ith` block. The characters `'W'` and `'B'` denote the colors white and black, respectively.

You are also given an integer `k`, which is the desired number of **consecutive** black blocks.

In one operation, you can **recolor** a white block such that it becomes a black block.

Return *the **minimum** number of operations needed such that there is at least **one** occurrence of* `k` *consecutive black blocks.* 

 

Original
Java
 **Example 1:** 

```
Input: blocks = "WBBWWBBWBW", k = 7
Output: 3
Explanation:
One way to achieve 7 consecutive black blocks is to recolor the 0th, 3rd, and 4th blocks
so that blocks = "BBBBBBBWBW". 
It can be shown that there is no way to achieve 7 consecutive black blocks in less than 3 operations.
Therefore, we return 3.

```

 **Example 2:** 

```
Input: blocks = "WBWBBBW", k = 2
Output: 0
Explanation:
No changes need to be made, since 2 consecutive black blocks already exist.
Therefore, we return 0.

```

 

 **Constraints:** 

- `n == blocks.length`
- `1 <= n <= 100`
- `blocks[i]` is either `'W'` or `'B'`.
- `1 <= k <= n`

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 3.23%)  
**Memory:** 42.8 MB (beats 5.20%)  
**Submitted:** 2026-12-28T09:54:27.281Z  

```java
class Solution {
    public int minimumRecolors(String blocks, int k) {

              int min =Integer.MAX_VALUE;
        for(int i=0;i<=blocks.length()-k;i++){
                int count =0;
            
            String sub  = blocks.substring(i,i+k);
            for(int j=0;j<sub.length();j++){
            if(sub.charAt(j) == 'W'){
                count++;
            }
             
            }
            if(count<min){
                min = count;
            }
           

        }
        return min;
        
    }
}




//  minm recolors to get k consecutive black blocks
// 1. traverse
// 2. use substring for start and end point
// 3. then in between string change the white color in the black color
// 4. and return their minm no
```

---

[View on LeetCode](https://leetcode.com/problems/minimum-recolors-to-get-k-consecutive-black-blocks/)