# Sum of Square Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a non-negative integer `c`, decide whether there're two integers `a` and `b` such that `a2 + b2 = c`.

 

Original
Java
 **Example 1:** 

```
Input: c = 5
Output: true
Explanation: 1  *1 + 2*  2 = 5

```

 **Example 2:** 

```
Input: c = 3
Output: false

```

 

 **Constraints:** 

- 0 <= c <= 231 - 1

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 88.87%)  
**Memory:** 41.8 MB (beats 54.22%)  
**Submitted:** 2026-12-02T13:17:03.668Z  

```java
class Solution {
    public boolean judgeSquareSum(int c) {
        

      long st=0;
      long  end =  (long)Math.sqrt(c);

     // int a=0;
     // int b=0;

        while(st<=end){
           // int mid = st+(end-st)/2;
          long sum = st*st + end*end;
            if(sum == c){
                return true;
            }else if(sum < c){
                st++;;
            }else{
                end--;
            }       
        }
   return false;
                 
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/sum-of-square-numbers/)