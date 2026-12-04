# Excel Sheet Column Title

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer `columnNumber`, return  *its corresponding column title as it appears in an Excel sheet*.

For example:

```
A -> 1
B -> 2
C -> 3
...
Z -> 26
AA -> 27
AB -> 28 
...

```

 

Original
Java
 **Example 1:** 

```
Input: columnNumber = 1
Output: "A"

```

 **Example 2:** 

```
Input: columnNumber = 28
Output: "AB"

```

 **Example 3:** 

```
Input: columnNumber = 701
Output: "ZY"

```

 

 **Constraints:** 

- 1 <= columnNumber <= 231 - 1

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 42.1 MB (beats 51.17%)  
**Submitted:** 2026-12-04T11:07:34.056Z  

```java
class Solution {
    public String convertToTitle(int columnNumber) {
         
          StringBuilder sb = new StringBuilder();

          while(columnNumber > 0){
            int r = (columnNumber-1)%26;
            sb.append((char)(r+'A'));
             columnNumber = (columnNumber-1)/26;
          }
             return sb.reverse().toString();
    }
}

// problem name excel sheet column title
// means given character and convert into number form
```

---

[View on LeetCode](https://leetcode.com/problems/excel-sheet-column-title/)