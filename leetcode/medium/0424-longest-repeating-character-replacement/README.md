# Longest Repeating Character Replacement

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given a string `s` and an integer `k`. You can choose any character of the string and change it to any other uppercase English character. You can perform this operation at most `k` times.

Return  *the length of the longest substring containing the same letter you can get after performing the above operations*.

 

Original
Java
 **Example 1:** 

```
Input: s = "ABAB", k = 2
Output: 4
Explanation: Replace the two 'A's with two 'B's or vice versa.

```

 **Example 2:** 

```
Input: s = "AABABBA", k = 1
Output: 4
Explanation: Replace the one 'A' in the middle with 'B' and form "AABBBBA".
The substring "BBBB" has the longest repeating letters, which is 4.
There may exists other ways to achieve this answer too.
```

 

 **Constraints:** 

- 1 <= s.length <= 105
- s consists of only uppercase English letters.
- 0 <= k <= s.length

## Solution

**Language:** Java  
**Runtime:** 11 ms (beats 53.61%)  
**Memory:** 45.8 MB (beats 40.06%)  
**Submitted:** 2026-12-15T06:34:30.623Z  

```java
class Solution {
    public int characterReplacement(String s, int k) {
          

         int left =0;
         int maxFreq =0;
         int maxLength =0;

         int[]freq = new int[26];

         for(int right =0;right<s.length();right++){
            char ch = s.charAt(right);

            freq[ch-'A']++;

            maxFreq = Math.max(maxFreq,freq[ch-'A']);

            int windowSize = right-left+1;

            if(windowSize-maxFreq>k){
                freq[s.charAt(left) - 'A']--;
                left++;
            }
            maxLength = Math.max(maxLength,right-left+1);
         }
         return maxLength;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-repeating-character-replacement/)