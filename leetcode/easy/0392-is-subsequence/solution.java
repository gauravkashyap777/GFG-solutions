class Solution {
    public boolean isSubsequence(String s, String t) {
        

        // for(int i=0;i<s.length();i++){
        //     boolean found = false;
        //     for(int j=0;j<t.length();j++){
        //         if(s.charAt(i) == t.charAt(j)){
        //             found = true;
        //             break;
        //         }
        //     }
        //     if(!found){
        //         return false;
        //     }
        // }
        // return true;


        int i=0;
        int j=0;

        while(i<s.length() && j<t.length()){

            if(s.charAt(i)== t.charAt(j)){
               // return true;
                i++;
            }
            
            j++;
        }
        return i == s.length();
    }
}