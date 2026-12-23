class Solution {
    public boolean isHappy(int n) {
    

       int i=0;
       int j = n-1;


            if(n<9){
                return false;
            }

           while(n>0){
           
           if(Math.sqrt(i) + Math.sqrt(j) !=1){
            return true;
            
           }
        }
        return true;  
    } 
} 