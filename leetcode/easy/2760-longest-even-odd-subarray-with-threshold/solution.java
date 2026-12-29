class Solution {
    public int longestAlternatingSubarray(int[] nums, int threshold) {
      
        
       
 
        //    int l = 0;
        //    int max = Integer.MIN_VALUE;

        //    int count =0;

        // for(int r=0;r<nums.length;r++){
              
        //  if(nums[r] <= threshold){
        //      return 0;
        // }
        //     if(r < nums.length - 1 && nums[r] % 2 != nums[r+1] % 2 ){
        //        count++;
        //     }       
        
        // if(count > max){
        //     max = count;
        // }
        // }                                
        //   return max;




      int count =0;
      int max =0;

      for(int i=0;i<nums.length;i++){

        if(nums[i] > threshold){
            count =0;
        }
         else if(count == 0){
            if(nums[i] % 2 ==0){
                count =1;
            }
         }else{
            if(nums[i] % 2 != nums[i-1]%2){
                count++;
            }else if(nums[i] % 2 ==0){
                count =1;
            }else{
                count =0;
            }
         }
         max = Math.max(max,count);
      }


    return max;


       
        
    }
}

