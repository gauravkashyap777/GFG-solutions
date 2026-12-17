class Solution {
    public int removeElement(int[] nums, int val) {
        
        int n = nums.length;
        ArrayList<Integer> ans = new ArrayList<>();


          
        for(int i=0;i<n;i++){
            if(nums[i] != val){
                ans.add(nums[i]);
                
            }
        }
             for(int i=0;i<ans.size();i++){
                nums[i] = ans.get(i);
             }
          return ans.size();
    }
}