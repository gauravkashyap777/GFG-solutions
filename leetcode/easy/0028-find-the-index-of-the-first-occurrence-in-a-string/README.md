# Find the Index of the First Occurrence in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings `needle` and `haystack`, return the index of the first occurrence of `needle` in `haystack`, or `-1` if `needle` is not part of `haystack`.

 

Original
Java
 **Example 1:** 

```
Input: haystack = "sadbutsad", needle = "sad"
Output: 0
Explanation: "sad" occurs at index 0 and 6.
The first occurrence is at index 0, so we return 0.

```

 **Example 2:** 

```
Input: haystack = "leetcode", needle = "leeto"
Output: -1
Explanation: "leeto" did not occur in "leetcode", so we return -1.

```

 

 **Constraints:** 

- 1 <= haystack.length, needle.length <= 104
- haystack and needle consist of only lowercase English characters.

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 18.82%)  
**Memory:** 42.5 MB (beats 63.34%)  
**Submitted:** 2026-12-03T06:03:18.807Z  

```java
class Solution {
    public int strStr(String haystack, String needle) {
        

        for(int i=0;i<=haystack.length()-needle.length();i++){
            for(int j=0;j<needle.length();j++){
                if(needle.charAt(j) != haystack.charAt(i+j)){
                   // return i;
                
                    break;
                }
                if( j == needle.length()-1){
                    return i;
                }
            }
        }
             return -1;
    }
}



//  given two string needle and haystack 
//   needle of first occurence is present in the haystack
//   
```

---

[View on LeetCode](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/)