# Longest Happy String

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

A string `s` is called **happy** if it satisfies the following conditions:

- `s` only contains the letters `'a'`, `'b'`, and `'c'`.
- `s` does not contain any of `"aaa"`, `"bbb"`, or `"ccc"` as a substring.
- `s` contains **at most** `a` occurrences of the letter `'a'`.
- `s` contains **at most** `b` occurrences of the letter `'b'`.
- `s` contains **at most** `c` occurrences of the letter `'c'`.

Given three integers `a`, `b`, and `c`, return *the **longest possible happy** string*. If there are multiple longest happy strings, return *any of them*. If there is no such string, return *the empty string* `""`.

A **substring** is a contiguous sequence of characters within a string.

 

Original
Java
 **Example 1:** 

```
Input: a = 1, b = 1, c = 7
Output: "ccaccbcc"
Explanation: "ccbccacc" would also be a correct answer.

```

 **Example 2:** 

```
Input: a = 7, b = 1, c = 0
Output: "aabaa"
Explanation: It is the only correct answer in this case.

```

 

 **Constraints:** 

- `0 <= a, b, c <= 100`
- `a + b + c > 0`

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 91.15%)  
**Memory:** 42.3 MB (beats 29.38%)  
**Submitted:** 2026-12-20T09:39:30.816Z  

```java
class Solution {
    public String longestDiverseString(int a, int b, int c) {
       
    //    Scanner scanner = new Scanner(System.in);
    //    String s = scanner.next();
       
    //     HashSet<Character> set = new HashSet<>();
    //     for(int i=0;i<s.length();i++){
    //       set.contains('a','b','c');
              
    //     }
    //        if(set.contains("aaa","bbb","ccc"))  {
    //             return false;
    //        }                                                                       
           
        StringBuilder sb = new StringBuilder();
       

while (a > 0 || b > 0 || c > 0) {

    int n = sb.length();

    if (a > 0 && a >= b && a >= c &&
        !(n >= 2 && sb.charAt(n-1) == 'a' && sb.charAt(n-2) == 'a')) {

        sb.append('a');
        a--;

    } 
    else if (b > 0 && b >= a && b >= c &&
        !(n >= 2 && sb.charAt(n-1) == 'b' && sb.charAt(n-2) == 'b')) {

        sb.append('b');
        b--;

    }
    else if (c > 0 &&
        !(n >= 2 && sb.charAt(n-1) == 'c' && sb.charAt(n-2) == 'c')) {

        sb.append('c');
        c--;

    }
    else if (a > 0 &&
        !(n >= 2 && sb.charAt(n-1) == 'a' && sb.charAt(n-2) == 'a')) {

        sb.append('a');
        a--;

    }
    else if (b > 0 &&
        !(n >= 2 && sb.charAt(n-1) == 'b' && sb.charAt(n-2) == 'b')) {

        sb.append('b');
        b--;

    }
    else {
        break;
    }
}

return sb.toString();

            
    } 
}



// take input of string s
//  take a hashset for store unique element
//  traverse
// check if set.contains('a','b','c')
//  if like aaaa then return false
```

---

[View on LeetCode](https://leetcode.com/problems/longest-happy-string/)