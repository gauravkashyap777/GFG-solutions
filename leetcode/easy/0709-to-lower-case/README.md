# To Lower Case

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s`, return  *the string after replacing every uppercase letter with the same lowercase letter*.

 

Original
Java
 **Example 1:** 

```
Input: s = "Hello"
Output: "hello"

```

 **Example 2:** 

```
Input: s = "here"
Output: "here"

```

 **Example 3:** 

```
Input: s = "LOVELY"
Output: "lovely"

```

 

 **Constraints:** 

- 1 <= s.length <= 100
- s consists of printable ASCII characters.

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 42.7 MB (beats 27.49%)  
**Submitted:** 2026-12-09T18:41:17.857Z  

```java
class Solution {
    public String toLowerCase(String s) {

        for(int i=0;i<s.length();i++){
            return s.toLowerCase();
        }
        return s.toString();
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/to-lower-case/)