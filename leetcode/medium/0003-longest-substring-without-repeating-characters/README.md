# Longest Substring Without Repeating Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s`, find the length of the  **longest**   **substring**  without duplicate characters.

 

Original
Java
 **Example 1:** 

```
Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.

```

 **Example 2:** 

```
Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.

```

 **Example 3:** 

```
Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.

```

 

 **Constraints:** 

- 0 <= s.length <= 105
- s consists of English letters, digits, symbols and spaces.

## Solution

**Language:** Java  
**Runtime:** 70 ms (beats 28.43%)  
**Memory:** 47.6 MB (beats 15.49%)  
**Submitted:** 2026-12-15T09:34:17.027Z  

```java
class Solution {
    public int lengthOfLongestSubstring(String s) {

        // HashSet<Character> set = new HashSet<>();
        // int count = 0;
        // int max = 0;
        // int left =0;
        // for (int i = 0; i < s.length(); i++) {
        //     char ch = s.charAt(i);
        //     if (!set.contains(ch)) {
        //         set.add(ch);
        //         count++;
        //     }else{
        //         while(set.contains(ch)){
        //             char remove = s.charAt(left);
        //             set.remove(remove);
        //             left++;
        //             count--;
        //            // count++;
        //         }
        //         set.add(ch);
        //         count++;
        //     }

        //         if (count > max) {
        //             max = count;
        //         }

        // }

        // return max;

        HashSet<Character> set = new HashSet<>();

        int count = 0;
        int max = 0;
        int left = 0;


        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (!set.contains(ch)) {
                set.add(ch);
                count++;
            } else {
                while (set.contains(ch)) {
                    char remove = s.charAt(left);
                    set.remove(remove);
                    left++;
                    count--;
                }
                set.add(ch);
                count++;
            }

            if (count > max) {
                max = count;
            }
        }

        return max;

    }
}

// longest substring without repeating character
// 1.  use hashmap for store unique value
// 2. traverse using for loop and take one one character for like char ch = s.charAt(i)
// 3. again use for loop and add in set of hashset
// 4. again for loop for count and return count 
```

---

[View on LeetCode](https://leetcode.com/problems/longest-substring-without-repeating-characters/)