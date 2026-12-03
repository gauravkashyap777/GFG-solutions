class Solution {
    public int lengthOfLastWord(String s) {

        int count = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) != ' ') {
            
                count++;
                

            } else if(count ==0){
                continue;
            }
            else{
                break;
            }
          
        }
        return count;
    }
}

//  length of last word
// here my approach is
// traverse from the end  and after will space come then break