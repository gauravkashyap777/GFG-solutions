class Solution {
    public int specialArray(int[] nums) {
        
        
          int count=0;
        for(int x=0;x<=nums.length;x++){
            count=0;
            for(int i =0;i<nums.length;i++){

                if(nums[i] >= x){
                    count++;
                }
            }

            if(count == x){
                return count;
            }
        }
        return -1;
    }
}