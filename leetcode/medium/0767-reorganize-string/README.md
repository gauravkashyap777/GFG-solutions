# Reorganize String

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s`, rearrange the characters of `s` so that any two adjacent characters are not the same.

Return *any possible rearrangement of* `s` *or return* `""` *if not possible*.

 

Original
Java
 **Example 1:** 

```
Input: s = "aab"
Output: "aba"

```

 **Example 2:** 

```
Input: s = "aaab"
Output: ""

```

 

 **Constraints:** 

- `1 <= s.length <= 500`
- `s` consists of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 99.28%)  
**Memory:** 42.5 MB (beats 50.34%)  
**Submitted:** 2026-12-18T07:13:13.860Z  

```java
class Solution {
    public String reorganizeString(String s) {

        //  for(int i=0;i<s.length()-1;i++){
        //     char ch = s.charAt(i);
        //     boolean found = false;
        //     if(s.charAt(i) ==  s.charAt(i+1)){
        //         found = true;
        //         i++;
        //         return "";
        //      }

        //  }
        //  return s.toString();

        int[] freq = new int[26];

        int n = s.length();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            freq[ch - 'a']++;
        }
        int max = 0;
        int val = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > max) {
                max = freq[i];
                val = i;
            }
        }

        if (max > (n + 1) / 2) {
            return "";
        }

        char[] res = new char[n];
        int index = 0;
        if (index >= n) {
            index = 1;
        }
        while (freq[val] > 0) {
            res[index] = (char) (val + 'a');
            index += 2;
            freq[val]--;

            if (index >= n) {
                index = 1;
            }
        }

        for (int i = 0; i < 26; i++) {
            while (freq[i] > 0) {
                res[index] = (char) (i + 'a');
                index += 2;

                if (index >= n) {
                    index = 1;
                }

                freq[i]--;
            }
        }

        return new String(res);

    }

}
```

---

[View on LeetCode](https://leetcode.com/problems/reorganize-string/)