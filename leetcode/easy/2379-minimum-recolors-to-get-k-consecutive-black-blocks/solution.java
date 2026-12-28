class Solution {
    public int minimumRecolors(String blocks, int k) {

              int min =Integer.MAX_VALUE;
        for(int i=0;i<=blocks.length()-k;i++){
                int count =0;
            
            String sub  = blocks.substring(i,i+k);
            for(int j=0;j<sub.length();j++){
            if(sub.charAt(j) == 'W'){
                count++;
            }
             
            }
            if(count<min){
                min = count;
            }
           

        }
        return min;
        
    }
}




//  minm recolors to get k consecutive black blocks
// 1. traverse
// 2. use substring for start and end point
// 3. then in between string change the white color in the black color
// 4. and return their minm no