# Permutation in String

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two strings `s1` and `s2`, return `true` if `s2` contains a permutation of `s1`, or `false` otherwise.

In other words, return `true` if one of `s1`'s permutations is the substring of `s2`.

 

Original
Java
 **Example 1:** 

```
Input: s1 = "ab", s2 = "eidbaooo"
Output: true
Explanation: s2 contains one permutation of s1 ("ba").

```

 **Example 2:** 

```
Input: s1 = "ab", s2 = "eidboaoo"
Output: false

```

 

 **Constraints:** 

- `1 <= s1.length, s2.length <= 104`
- `s1` and `s2` consist of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 6 ms (beats 92.37%)  
**Memory:** 43.5 MB (beats 56.52%)  
**Submitted:** 2026-12-18T11:01:43.376Z  

```java
class Solution {
    public boolean checkInclusion(String s1, String s2) {

             
            //  for(int i=0;i<s1.length();i++){
            //     for(int j=0;j<s2.length();j++){

            //         if(!s1.contains(s2)){
            //             return false;
            //         }
            //     }
            //  }
            //  return true;


            int[] freq1 = new int[26];
            int[] freq2 = new int[26];
              int window = s1.length();  // Declare window

                   if(s2.length()<s1.length()){
                    return false;
                   }
           for(int i=0;i<s1.length();i++) {
             char ch1 = s1.charAt(i);

             freq1[ch1-'a']++;
           }

           for(int j=0;j<s1.length();j++){
               char ch2 = s2.charAt(j);

               freq2[ch2-'a']++;
           }

           if(isMatched(freq1,freq2)){
            return true;
           }
           for(int i = window; i < s2.length(); i++){

            // Remove outgoing character
            char remove = s2.charAt(i - window);
            freq2[remove - 'a']--;

            // Add incoming character
            char add = s2.charAt(i);
            freq2[add - 'a']++;

            if(isMatched(freq1, freq2)){
                return true;
            }
        }
    
             return false;
    }
         private boolean isMatched(int freq1[],int freq2[]){
            for(int i=0;i<26;i++){
                if(freq1[i] != freq2[i]){
                    return false;
                }
            }
            return true;
         }

    
}
```

---

[View on LeetCode](https://leetcode.com/problems/permutation-in-string/)