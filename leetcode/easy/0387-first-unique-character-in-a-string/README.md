# First Unique Character in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s`, find the  **first**  non-repeating character in it and return its index. If it  **does not**  exist, return `-1`.

 

Original
Java
 **Example 1:** 

 **Input:**  s = "leetcode"

 **Output:**  0

 **Explanation:** 

The character `'l'` at index 0 is the first character that does not occur at any other index.

 **Example 2:** 

 **Input:**  s = "loveleetcode"

 **Output:**  2

 **Example 3:** 

 **Input:**  s = "aabb"

 **Output:**  -1

 

 **Constraints:** 

- 1 <= s.length <= 105
- s consists of only lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 26 ms (beats 50.73%)  
**Memory:** 46.4 MB (beats 65.12%)  
**Submitted:** 2026-12-08T09:10:02.371Z  

```java
class Solution {
    public int firstUniqChar(String s) {
        
    //  HashMap<Character,Integer> map = new HashMap<>();
        
       for(int i=0;i<s.length();i++){
             char ch = s.charAt(i);

          if(s.indexOf(ch) == s.lastIndexOf(ch)){
            return i;
          }

       }
       return -1;
        
    }
}

// we have need to traverse and check that letter is  present in the string then return index;
```

---

[View on LeetCode](https://leetcode.com/problems/first-unique-character-in-a-string/)