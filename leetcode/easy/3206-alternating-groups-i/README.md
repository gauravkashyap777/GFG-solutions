# Alternating Groups I

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

There is a circle of red and blue tiles. You are given an array of integers `colors`. The color of tile `i` is represented by `colors[i]`:

- `colors[i] == 0` means that tile `i` is **red**.
- `colors[i] == 1` means that tile `i` is **blue**.

Every 3 contiguous tiles in the circle with **alternating** colors (the middle tile has a different color from its **left** and **right** tiles) is called an **alternating** group.

Return the number of **alternating** groups.

 **Note** that since `colors` represents a **circle**, the **first** and the **last** tiles are considered to be next to each other.

 

Original
Java
 **Example 1:** 

 **Input:** colors = [1,1,1]

 **Output:** 0

 **Explanation:** 

 **Example 2:** 

 **Input:** colors = [0,1,0,0,1]

 **Output:** 3

 **Explanation:** 

Alternating groups:

 

 **Constraints:** 

- `3 <= colors.length <= 100`
- `0 <= colors[i] <= 1`

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 100.00%)  
**Memory:** 44.8 MB (beats 5.77%)  
**Submitted:** 2026-12-31T10:32:36.270Z  

```java
class Solution {
    public int numberOfAlternatingGroups(int[] colors) {
        
        // //  int left =0;
        // //  int right =0;
        // int count =0;
        //    for(int i=0;i<colors.length;i++){
        //     for(int j=0;j<colors.length;j++){

        //      int prev = (j-1+colors.length)%colors.length;
             
        //      if(colors[i] == colors[j] && colors[prev] == colors[j]){
        //         return 0;
        //      }

        //     }
        //  }
             
        //      return colors.length;



                   int count=0;
                 for(int i=0;i<colors.length;i++){

                    int prev = (i-1+colors.length)%colors.length;
                    int next = (i+1)%colors.length;

                    if(colors[prev] != colors[i] && colors[i] != colors[next]){
                        count++;
                    }
                 }
                 return count;

    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/alternating-groups-i/)