class Solution {
    public int strStr(String haystack, String needle) {
        

        for(int i=0;i<=haystack.length()-needle.length();i++){
            for(int j=0;j<needle.length();j++){
                if(needle.charAt(j) != haystack.charAt(i+j)){
                   // return i;
                
                    break;
                }
                if( j == needle.length()-1){
                    return i;
                }
            }
        }
             return -1;
    }
}



//  given two string needle and haystack 
//   needle of first occurence is present in the haystack
//   