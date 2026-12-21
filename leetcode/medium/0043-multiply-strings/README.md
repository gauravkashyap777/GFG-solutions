# Multiply Strings

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two non-negative integers `num1` and `num2` represented as strings, return the product of `num1` and `num2`, also represented as a string.

 **Note:**  You must not use any built-in BigInteger library or convert the inputs to integer directly.

 

Original
Java
 **Example 1:** 

```
Input: num1 = "2", num2 = "3"
Output: "6"

```

 **Example 2:** 

```
Input: num1 = "123", num2 = "456"
Output: "56088"

```

 

 **Constraints:** 

- `1 <= num1.length, num2.length <= 200`
- `num1` and `num2` consist of digits only.
- Both `num1` and `num2` do not contain any leading zero, except the number `0` itself.

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 14.48%)  
**Memory:** 43.1 MB (beats 58.58%)  
**Submitted:** 2026-12-21T16:44:28.980Z  

```java
class Solution {
    public String multiply(String num1, String num2) {

     
        //     int i= num1.length()-1;
        //     int j = num2.length()-1;
        //     int carry =0;

        //    StringBuilder sb = new StringBuilder();

        //     while(i > 0 || j>0 || carry > 0){
                
        //         int mul =1;

        //         if(i>0){
        //             mul *= num1.charAt(i) - '0';
        //             i--;
        //         }
        //         if(j>0){
        //             mul *= num2.charAt(j) - '0';
        //             j--;
        //         }
        //         sb.append(mul%10);
        //         carry = mul/10;

        //     }
        //     return sb.reverse().toString();




   

        if(num1.equals("0") || num2.equals("0")){
            return "0";
        }

        int m = num1.length();
        int n = num2.length();

        int[] result = new int[m+n];

        for(int i=m-1; i>=0; i--){

            int carry = 0;

            for(int j=n-1; j>=0; j--){

                int mul = (num1.charAt(i)-'0') *
                          (num2.charAt(j)-'0');

                int sum = mul + carry + result[i+j+1];

                result[i+j+1] = sum % 10;

                carry = sum / 10;
            }

            result[i] += carry;
        }

        StringBuilder sb = new StringBuilder();

        for(int digit : result){

            if(sb.length() == 0 && digit == 0){
                continue;
            }

            sb.append(digit);
        }

        return sb.toString();
           
           



    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/multiply-strings/)