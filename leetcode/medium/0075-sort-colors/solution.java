class Solution {
    public void sortColors(int[] nums) {

        int n = nums.length;

        for(int i=0;i<n-1;i++){
            int min =i;
          for(int j=i+1;j<n;j++){
            if(nums[j] < nums[min]){
                min =j;
            }
          }
           int temp = nums[i];
            nums[i] = nums[min];
            nums[min] = temp;
        }
   
    }
}

// 1.traverse using two for loop
// 2. after first loop we declare min =j for finding min no one by one
// 3. then we apply swapping of logic
// 4. sort colors