class Solution {
    public int findPairs(int[] nums, int k) {
        
        int n = nums.length;
          int count=0;
         HashSet<String> st = new HashSet<>();

        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(Math.abs(nums[i] - nums[j]) == k){
                     if(st.add(Math.min(nums[i],nums[j]) + "," + Math.max(nums[i],nums[j]))) {
                       count++;
}

                }
            }
        }
        return count;
    }
}