class Solution {
    int max=0;
    int start =0;
    int end =0;
    public boolean isPalindrome(String s, int i,int j){

        while(i<j){

            char ch1 = s.charAt(i);
            char ch2 = s.charAt(j);

            if(ch1!=ch2){
                return false;
               
            }
             i++;
                j--;
        }
            return true;
        
    }
    public String longestPalindrome(String s) {



        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){

                if(isPalindrome(s,i,j) == true){
                    if(j-i+1>max){
                        max = j-i+1;
                        start = i;
                        end = j;
                    }
                }
            }
        }





        return s.substring(start,end+1);




        //  int i=0;
        //  int j=s.length()-1;
        //       while(i<j){
            
        //     if(s.charAt(i) == s.charAt(j)){
        //          return s.substring(i,j+1);
        //    } 
              
        //         i++;
        //           j--; 
        //     }
            
        // return s.toString();
    }
}