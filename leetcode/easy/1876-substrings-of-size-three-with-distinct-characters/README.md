# Substrings of Size Three with Distinct Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A string is **good** if there are no repeated characters.

Given a string `s`​​​​​, return *the number of **good substrings** of length **three** in* `s`​​​​​​.

Note that if there are multiple occurrences of the same substring, every occurrence should be counted.

A **substring** is a contiguous sequence of characters in a string.

 

Original
Java
 **Example 1:** 

```
Input: s = "xyzzaz"
Output: 1
Explanation: There are 4 substrings of size 3: "xyz", "yzz", "zza", and "zaz". 
The only good substring of length 3 is "xyz".

```

 **Example 2:** 

```
Input: s = "aababcabc"
Output: 4
Explanation: There are 7 substrings of size 3: "aab", "aba", "bab", "abc", "bca", "cab", and "abc".
The good substrings are "abc", "bca", "cab", and "abc".

```

 

 **Constraints:** 

- `1 <= s.length <= 100`
- `s`​​​​​​ consists of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 99.28%)  
**Memory:** 42.5 MB (beats 55.48%)  
**Submitted:** 2026-12-24T09:20:04.862Z  

```java
class Solution {
    public int countGoodSubstrings(String s) {

        int n = s.length();

        if (n < 3) {
            return 0;
        }
        int count = 0;
        char a = s.charAt(0);
        char b = s.charAt(1);
        char c = s.charAt(2);

        for (int i = 2; i < n; i++) {

            if (a != b && b != c && c != a) {
                count++;

            }
            a = b;
            b = c;

            if(i+1<n){
                c = s.charAt(i+1);
            }

        }

        return count;

    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/substrings-of-size-three-with-distinct-characters/)