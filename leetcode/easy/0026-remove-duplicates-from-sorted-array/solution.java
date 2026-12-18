class Solution {
    public int removeDuplicates(int[] nums) {

         int n = nums.length;
            
            TreeSet<Integer> st = new TreeSet<>();
          // int count=0;
            int index=0;
        for(int i=0;i<n;i++){
            st.add(nums[i]);
  
        }
        for(int val:st){
            nums[index] = val;
            index++;
        }

          return st.size();
    }
}      