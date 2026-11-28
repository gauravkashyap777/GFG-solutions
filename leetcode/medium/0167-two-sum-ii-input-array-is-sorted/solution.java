class Solution {
    public int[] twoSum(int[] numbers, int target) {
        
        // int n = numbers.length;
        // int index1 = -1;
        // int index2 = -1;
        // for(int i=0;i<n;i++){
        //     for(int j=i+1;j<n;j++){
        //         if(numbers[i] + numbers[j] == target){
        //             index1 = i+1;
        //             index2 = j+1;
        //              return new int[]{index1,index2};

        //         }
        //     }

        // }
        //     return new int[]{index1,index2};

        int i =0;
        int j = numbers.length-1;

        while(i<j){
          
          int sum = numbers[i] + numbers[j];
          if(sum  == target){
                return new int[]{i+1,j
                +1};
          }else if(sum<target){
                         i++;

          }else{
             j--;

          }
        }
        return new int[]{-1,-1};
    }
}