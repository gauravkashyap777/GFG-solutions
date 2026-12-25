class Solution {
    public int removeElement(int[] nums, int val) {
     
          ArrayList<Integer> ans = new ArrayList<>();
               
          for(int i=0;i<nums.length;i++){

            if(nums[i] != val){
                ans.add(nums[i]);
            }
          }
         
          return ans.size();
    }
}