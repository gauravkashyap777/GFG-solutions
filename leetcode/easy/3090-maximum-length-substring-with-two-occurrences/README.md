# Maximum Length Substring With Two Occurrences

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s`, return the **maximum** length of a substring such that it contains *at most two occurrences* of each character.

 

Original
Java
 **Example 1:** 

 **Input:** s = "bcbbbcba"

 **Output:** 4

 **Explanation:** 

The following substring has a length of 4 and contains at most two occurrences of each character: `"bcbbbcba"`.

 **Example 2:** 

 **Input:** s = "aaaa"

 **Output:** 2

 **Explanation:** 

The following substring has a length of 2 and contains at most two occurrences of each character: `"aaaa"`.

 

 **Constraints:** 

- `2 <= s.length <= 100`
- `s` consists only of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 46.06%)  
**Memory:** 43.7 MB (beats 20.48%)  
**Submitted:** 2026-12-30T10:16:29.439Z  

```java

class Solution {
    public int maximumLengthSubstring(String s) {

        int left = 0;
        int max = 0;

        HashMap<Character, Integer> map = new HashMap<>();

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            map.put(ch, map.getOrDefault(ch, 0) + 1);

            while (map.get(ch) > 2) {

                char leftChar = s.charAt(left);

                map.put(leftChar, map.get(leftChar) - 1);

                left++;
            }

            max = Math.max(max, right - left + 1);
        }

        return max;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/maximum-length-substring-with-two-occurrences/)