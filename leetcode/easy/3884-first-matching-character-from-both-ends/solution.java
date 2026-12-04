class Solution {
    public int firstMatchingIndex(String s) {
        
        int i = 0;
        int j = s.length()-1;

        while(i<=j){
            if( s.charAt(i) == s.charAt(j) ){
                return i;
            }
            // if(s.charAt(i) == s.charAt(i+1)){
            //     return 0;
            // }
            i++;
            j--;
        }
        return -1;
    }
}