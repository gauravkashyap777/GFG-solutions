# Remove Duplicates from Sorted Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer array `nums` sorted in **non-decreasing order**. Let `k` be the number of distinct elements in `nums`.

Your task is to:

- Modify `nums` **in-place** so that its first `k` elements contain each distinct value exactly once, in sorted order.
- Return `k`.

Only the first `k` elements of `nums` are checked. The remaining elements can have any value, and you do not need to change the length of the array.

 **Custom Judge:** 

The judge will test your solution with the following code:

```
int[] nums = [...]; // Input array
int[] expectedNums = [...]; // The expected answer with correct length

int k = removeDuplicates(nums); // Calls your implementation

assert k == expectedNums.length;
for (int i = 0; i < k; i++) {
    assert nums[i] == expectedNums[i];
}

```

If all assertions pass, then your solution will be **accepted**.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,1,2]
Output: 2, nums = [1,2,_]
Explanation: Your function should return k = 2, with the first two elements of nums being 1 and 2 respectively.
It does not matter what you leave beyond the returned k (hence they are underscores).

```

 **Example 2:** 

```
Input: nums = [0,0,1,1,1,2,2,3,3,4]
Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]
Explanation: Your function should return k = 5, with the first five elements of nums being 0, 1, 2, 3, and 4 respectively.
It does not matter what you leave beyond the returned k (hence they are underscores).

```

 

 **Constraints:** 

- `1 <= nums.length <= 3 * 104`
- `-100 <= nums[i] <= 100`
- `nums` is sorted in **non-decreasing** order.

## Solution

**Language:** Java  
**Runtime:** 6 ms (beats 4.42%)  
**Memory:** 46.5 MB (beats 10.07%)  
**Submitted:** 2026-12-18T16:59:17.651Z  

```java
class Solution {
    public int removeDuplicates(int[] nums) {

         int n = nums.length;
            
            TreeSet<Integer> st = new TreeSet<>();
          // int count=0;
            int index=0;
        for(int i=0;i<n;i++){
            st.add(nums[i]);
  
        }
        for(int val:st){
            nums[index] = val;
            index++;
        }

          return st.size();
    }
}      
```

---

[View on LeetCode](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)