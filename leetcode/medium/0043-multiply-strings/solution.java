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
