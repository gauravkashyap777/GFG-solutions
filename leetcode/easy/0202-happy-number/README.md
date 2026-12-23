# Happy Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Write an algorithm to determine if a number `n` is happy.

A **happy number** is a number defined by the following process:

- Starting with any positive integer, replace the number by the sum of the squares of its digits.
- Repeat the process until the number equals 1 (where it will stay), or it **loops endlessly in a cycle** which does not include 1.
- Those numbers for which this process **ends in 1** are happy.

Return `true` *if* `n` *is a happy number, and* `false` *if not*.

 

Original
Java
 **Example 1:** 

```
Input: n = 19
Output: true
Explanation:
12 + 92 = 82
82 + 22 = 68
62 + 82 = 100
12 + 02 + 02 = 1

```

 **Example 2:** 

```
Input: n = 2
Output: false

```

 

 **Constraints:** 

- `1 <= n <= 231 - 1`

## Solution

**Language:** Java  
**Runtime:** 0 ms  
**Memory:** 41.1 MB  
**Submitted:** 2026-12-23T14:00:15.451Z  

```java
class Solution {
    public boolean isHappy(int n) {
    

       int i=0;
       int j = n-1;


            if(n<9){
                return false;
            }

           while(n>0){
           
           if(Math.sqrt(i) + Math.sqrt(j) !=1){
            return true;
            
           }
        }
        return true;  
    } 
} 
```

---

[View on LeetCode](https://leetcode.com/problems/happy-number/)