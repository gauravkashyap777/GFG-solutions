class Solution {
    public int findDuplicate(int[] nums) {
    

        HashSet<Integer> set = new HashSet<>();
       for(int i=0;i<nums.length;i++){
        if(!set.contains(nums[i])){
            set.add(nums[i]);
        }else{
           
            return nums[i];
           
        }

       }
       return -1;
       
    }
}

// 1. use hashset for store duplicate no
// 2.  traverse
// 3.  we will check if no is not contains then add in the hashset
// 4. if no is contains then return that no

// find duplicate no