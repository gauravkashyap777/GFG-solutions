class Solution {
    public boolean checkInclusion(String s1, String s2) {

             
            //  for(int i=0;i<s1.length();i++){
            //     for(int j=0;j<s2.length();j++){

            //         if(!s1.contains(s2)){
            //             return false;
            //         }
            //     }
            //  }
            //  return true;


            int[] freq1 = new int[26];
            int[] freq2 = new int[26];
              int window = s1.length();  // Declare window

                   if(s2.length()<s1.length()){
                    return false;
                   }
           for(int i=0;i<s1.length();i++) {
             char ch1 = s1.charAt(i);

             freq1[ch1-'a']++;
           }

           for(int j=0;j<s1.length();j++){
               char ch2 = s2.charAt(j);

               freq2[ch2-'a']++;
           }

           if(isMatched(freq1,freq2)){
            return true;
           }
           for(int i = window; i < s2.length(); i++){

            // Remove outgoing character
            char remove = s2.charAt(i - window);
            freq2[remove - 'a']--;

            // Add incoming character
            char add = s2.charAt(i);
            freq2[add - 'a']++;

            if(isMatched(freq1, freq2)){
                return true;
            }
        }
    
             return false;
    }
         private boolean isMatched(int freq1[],int freq2[]){
            for(int i=0;i<26;i++){
                if(freq1[i] != freq2[i]){
                    return false;
                }
            }
            return true;
         }

    
}