# Letter Combinations of a Phone Number

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string containing digits from `2-9` inclusive, return all possible letter combinations that the number could represent. Return the answer in  **any order**.

A mapping of digits to letters (just like on the telephone buttons) is given below. Note that 1 does not map to any letters.

 

Original
Java
 **Example 1:** 

```
Input: digits = "23"
Output: ["ad","ae","af","bd","be","bf","cd","ce","cf"]

```

 **Example 2:** 

```
Input: digits = "2"
Output: ["a","b","c"]

```

 

 **Constraints:** 

- 1 <= digits.length <= 4
- digits[i] is a digit in the range ['2', '9'].

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 36.41%)  
**Memory:** 48.5 MB (beats 10.68%)  
**Submitted:** 2026-12-14T10:34:58.599Z  

```java
class Solution {
    public List<String> letterCombinations(String digits) {

       ArrayList<String> ans = new ArrayList<>();
       
       if(digits.length() == 0){
        return ans;
       }
          

       String[] letter = {
        "", "", "abc", "def","ghi","jkl","mno","pqrs","tuv", "wxyz"
       };

       backtrack(digits,0,"",letter,ans);

       return ans;
    }
     
               

    public void backtrack(String digits,int index,String current,String[] letter,
                               List<String> ans){

                                if(index == digits.length()){
                                    ans.add(current);
                                    return;
                                }


                int digit = digits.charAt(index) - '0';
                String s = letter[digit];

                for(int i=0;i<s.length();i++){
                    backtrack(digits,index+1, current+s.charAt(i),letter,ans);
                }
                               
                 
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/letter-combinations-of-a-phone-number/)