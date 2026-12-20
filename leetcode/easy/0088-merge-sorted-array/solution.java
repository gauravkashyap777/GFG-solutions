class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {


    // //  Arrays.sort(nums1);
    //  // Arrays.sort(nums2);

    //   ArrayList<Integer> ans = new ArrayList<>();

    //  // int [][] arr = new int[m][n];
    //   for(int i=0;i<m;i++){
    //     for(int j=0;j<n;j++){
    //         ans.add(nums1[i]);
    //         ans.add(nums2[j]);
    //     }
    //   } 
         
         int i = 0;
         int j = 0;
         int index =0;
      int[] arr = new int[m+n];

         while(i < m && j< n){
           
           if(nums1[i]<nums2[j]){
               arr[index] = nums1[i];
               i++;
           }else{
              arr[index] = nums2[j];
              j++;
           }
           index++;

            
         }

         while(i < m){
            arr[index] = nums1[i];
            i++;
            index++;

         }
         while(j<n){
            arr[index] = nums2[j];
            j++;
            index++;
         }
         for(int k=0;k<m+n;k++){
            nums1[k] = arr[k];
         }

    }
} 



   // sort num1 and num2
   // take a arraylist for store duplicate number
   // traverse using two loops
   // and store in the ans 