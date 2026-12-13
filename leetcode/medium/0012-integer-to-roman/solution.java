class Solution {
    public String intToRoman(int num) {


        int[] values = {1000,900,500,400,100,90,50,40,10,9,5,4,1};
        String[] symbols ={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};

        StringBuilder result = new StringBuilder();

         for(int i=0;i<values.length;i++){
            while(num >= values[i]){
                result.append(symbols[i]);
                num = num-values[i];
            }
         }
         return result.toString();
        
    }
}


//  if a value does not start with 4 and 9 then select the max value and sub from the innput 
//  and after append that symbol in the result 
//  sub its value and convert the remainder to a roman numeral.
//  