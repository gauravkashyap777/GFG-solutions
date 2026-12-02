class Solution {
    public boolean judgeSquareSum(int c) {
        

      long st=0;
      long  end =  (long)Math.sqrt(c);

     // int a=0;
     // int b=0;

        while(st<=end){
           // int mid = st+(end-st)/2;
          long sum = st*st + end*end;
            if(sum == c){
                return true;
            }else if(sum < c){
                st++;;
            }else{
                end--;
            }       
        }
   return false;
                 
    }
}