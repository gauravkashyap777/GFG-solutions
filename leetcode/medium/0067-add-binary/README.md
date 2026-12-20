# Add Binary

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two binary strings `a` and `b`, return *their sum as a binary string*.

 

Original
Java
 **Example 1:** 

```
Input: a = "11", b = "1"
Output: "100"

```

 **Example 2:** 

```
Input: a = "1010", b = "1011"
Output: "10101"

```

 

 **Constraints:** 

- `1 <= a.length, b.length <= 104`
- `a` and `b` consist only of `'0'` or `'1'` characters.
- Each string does not contain leading zeros except for the zero itself.

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 90.36%)  
**Memory:** 42.9 MB (beats 62.98%)  
**Submitted:** 2026-12-20T10:26:37.985Z  

```java
class Solution {
    public String addBinary(String a, String b) {


        int i = a.length()-1;
        int j = b.length()-1;
        int carry =0;

        StringBuilder ans = new StringBuilder();

        while(i>=0 || j>=0 || carry> 0){

          int sum = carry;

          if(i>=0){
             sum += a.charAt(i) -'0';
             i--;
          }
          if(j>=0){
            sum += b.charAt(j) -'0';
            j--;
          }
          ans.append(sum%2);
          carry = sum/2;

        }
        return ans.reverse().toString();
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/add-binary/)