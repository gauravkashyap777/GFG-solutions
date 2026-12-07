# Reverse Vowels of a String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s`, reverse only all the vowels in the string and return it.

The vowels are `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`, and they can appear in both lower and upper cases, more than once.

 

Original
Java
 **Example 1:** 

 **Input:**  s = "IceCreAm"

 **Output:**  "AceCreIm"

 **Explanation:** 

The vowels in `s` are `['I', 'e', 'e', 'A']`. On reversing the vowels, s becomes `"AceCreIm"`.

 **Example 2:** 

 **Input:**  s = "leetcode"

 **Output:**  "leotcede"

 

 **Constraints:** 

- 1 <= s.length <= 3 * 105
- s consist of printable ASCII characters.

## Solution

**Language:** Java  
**Runtime:** 6 ms (beats 18.06%)  
**Memory:** 45 MB (beats 99.36%)  
**Submitted:** 2026-12-07T10:52:05.241Z  

```java
class Solution {
    public String reverseVowels(String s) {
        
         StringBuilder sb = new StringBuilder(s);

          int i=0;
          int j = sb.length()-1;

          while(i<j){
            char ch1=sb.charAt(i);
            char ch2 =sb.charAt(j);

            boolean v1 = (ch1 == 'a') || (ch1 == 'A') ||
                         (ch1 == 'e') || (ch1 == 'E') ||
                          (ch1 == 'i') || (ch1 == 'I') ||
                           (ch1 == 'o') || (ch1 == 'O') ||
                            (ch1 == 'u') || (ch1 == 'U');

            boolean v2 = (ch2 == 'a') || (ch2 == 'A') ||
                         (ch2 == 'e') || (ch2 == 'E') ||
                          (ch2 == 'i') || (ch2 == 'I') ||
                           (ch2 == 'o') || (ch2 == 'O') ||
                            (ch2 == 'u') || (ch2 == 'U');
          
          if(!v1){
            i++;
          }else if(!v2){
            j--;
          }else{

             char temp = sb.charAt(i);
             sb.setCharAt(i,sb.charAt(j));
             sb.setCharAt(j,temp);
             i++;
             j--;
          }
          }

          return sb.toString();

    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/reverse-vowels-of-a-string/)