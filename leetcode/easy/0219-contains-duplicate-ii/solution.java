class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {



        // for(int i=0;i<nums.length;i++){

        //     if(nums[i] == k){
        //         return true;
        //     }
        // }
        // return false;


        // int i=0;
        // int j=nums.length-1;

        //  while(i<j){

        //     if(nums[i] == nums[j] && Math.abs(i-j) <= k ){
        //          return true;
        //     }
        //        i++;
        //        j--;
        //  }
        //  return false;

           

           HashMap<Integer,Integer> map = new HashMap<>();
            // int index =0;
             for(int i=0;i<nums.length;i++){
                    if(map.containsKey(nums[i])){
                            int idx = map.get(nums[i]);

                            if(Math.abs(i-idx) <=k){
                                return true;
                            }

                    }
                       
                        map.put(nums[i],i);
                    
           }

           return false;
    }
}