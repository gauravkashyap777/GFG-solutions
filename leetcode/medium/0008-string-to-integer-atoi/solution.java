class Solution {
    public int myAtoi(String s) {

       int i=0;
       int n = s.length();

       while(i<n && s.charAt(i) == ' '){
               i++;
       }
          int sign = 1;
          if(i<n && s.charAt(i) == '-'){
              sign = -1;
              i++;
          }
          else if(i<n && s.charAt(i) == '+'){
            sign = 1;
               i++;
          }

           long num =0;
          while(i<n){
            char ch = s.charAt(i);

            if(ch < '0' || ch > '9'){
                break;
            }
            num = num*10+(ch-'0');

            if(sign*num > Integer.MAX_VALUE){
                return Integer.MAX_VALUE;
            }
            if(sign*num < Integer.MIN_VALUE){
                return Integer.MIN_VALUE;
            }
            i++;
          }
          return (int)(sign*num);
    }
}


// 1. if whitespace is read then ignore them
// 2. if char is not in digit form then stops
// 3. if check first digit is not a no then return
// 4. if '',+,-,'.' present in the middle then ignore them 

