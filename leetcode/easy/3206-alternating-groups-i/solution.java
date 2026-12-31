class Solution {
    public int numberOfAlternatingGroups(int[] colors) {
        
        // //  int left =0;
        // //  int right =0;
        // int count =0;
        //    for(int i=0;i<colors.length;i++){
        //     for(int j=0;j<colors.length;j++){

        //      int prev = (j-1+colors.length)%colors.length;
             
        //      if(colors[i] == colors[j] && colors[prev] == colors[j]){
        //         return 0;
        //      }

        //     }
        //  }
             
        //      return colors.length;



                   int count=0;
                 for(int i=0;i<colors.length;i++){

                    int prev = (i-1+colors.length)%colors.length;
                    int next = (i+1)%colors.length;

                    if(colors[prev] != colors[i] && colors[i] != colors[next]){
                        count++;
                    }
                 }
                 return count;

    }
}
