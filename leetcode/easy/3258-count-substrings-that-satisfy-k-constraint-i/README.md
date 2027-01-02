# Count Substrings That Satisfy K-Constraint I

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given a **binary** string `s` and an integer `k`.

A **binary string** satisfies the **k-constraint** if **either** of the following conditions holds:

- The number of `0`'s in the string is at most `k`.
- The number of `1`'s in the string is at most `k`.

Return an integer denoting the number of substrings of `s` that satisfy the **k-constraint**.

 

Original
Java
 **Example 1:** 

 **Input:** s = "10101", k = 1

 **Output:** 12

 **Explanation:** 

Every substring of `s` except the substrings `"1010"`, `"10101"`, and `"0101"` satisfies the k-constraint.

 **Example 2:** 

 **Input:** s = "1010101", k = 2

 **Output:** 25

 **Explanation:** 

Every substring of `s` except the substrings with a length greater than 5 satisfies the k-constraint.

 **Example 3:** 

 **Input:** s = "11111", k = 1

 **Output:** 15

 **Explanation:** 

All substrings of `s` satisfy the k-constraint.

 

 **Constraints:** 

- `1 <= s.length <= 50 `
- `1 <= k <= s.length`
- `s[i]` is either `'0'` or `'1'`.

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 13.75%)  
**Memory:** 43.5 MB (beats 7.22%)  
**Submitted:** 2027-01-02T09:45:14.883Z  

```java
class Solution {
    public int countKConstraintSubstrings(String s, int k) {



             int ans =0;
          for(int i=0;i<s.length();i++){
                int count1=0;
                int count2=0;

                for(int j=i;j<s.length();j++){

                    if(s.charAt(j) == '0'){
                        count1++;
                    }else{
                        count2++;
                    }

                    if(count1 <=k || count2 <= k){
                         ans++;
                    }
                }
          }

          return ans;
    }
}

//  traverse and declare a count 
//  substring i,i+k; and store int the sub 
//  then check sub of 0 and 1 atmost k
//  then return count
```

---

[View on LeetCode](https://leetcode.com/problems/count-substrings-that-satisfy-k-constraint-i/)