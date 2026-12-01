class Solution {
    public int findLength(int[] nums1, int[] nums2) {

        
        int max = 0;
       // int count =0;
        for (int i = 0; i < nums1.length; i++) {
            
            for (int j = 0; j < nums2.length; j++) {
                int count =0;
                while(i+count < nums1.length && 
                       j+count < nums2.length &&
                         nums1[i+count] == nums2[j+count] ){
                
                    count++;
                         }
                
                if (count > max) {
                    max = count;
                }

            }
        }
        return max;
    }
}

//  traverse using two loops
//  according to me check like nums1[i] != nums2[j]  then  count =0;
//  if found then both will be increase
// also  count
//  if count > max then return max
//  return max