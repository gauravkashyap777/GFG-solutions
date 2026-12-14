# Group Anagrams

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of strings `strs`, group the anagrams together. You can return the answer in  **any order**.

 

Original
Java
 **Example 1:** 

 **Input:**  strs = ["eat","tea","tan","ate","nat","bat"]

 **Output:**  [["bat"],["nat","tan"],["ate","eat","tea"]]

 **Explanation:** 

- There is no string in strs that can be rearranged to form "bat".
- The strings "nat" and "tan" are anagrams as they can be rearranged to form each other.
- The strings "ate", "eat", and "tea" are anagrams as they can be rearranged to form each other.

 **Example 2:** 

 **Input:**  strs = [""]

 **Output:**  [[""]]

 **Example 3:** 

 **Input:**  strs = ["a"]

 **Output:**  [["a"]]

 

 **Constraints:** 

- 1 <= strs.length <= 104
- 0 <= strs[i].length <= 100
- strs[i] consists of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 7 ms (beats 86.44%)  
**Memory:** 49.4 MB (beats 39.59%)  
**Submitted:** 2026-12-14T17:17:44.149Z  

```java
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

           HashMap<String, List<String>> map = new HashMap<>();

           for(int i=0;i<strs.length;i++){
            char[] ch = strs[i].toCharArray();

            Arrays.sort(ch);

            String key = new String(ch);

            if(!map.containsKey(key)){
                map.put(key,new ArrayList<>());
            }
            map.get(key).add(strs[i]);
           }

           return new ArrayList<>(map.values());
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/group-anagrams/)