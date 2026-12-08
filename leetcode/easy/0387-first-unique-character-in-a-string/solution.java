class Solution {
    public int firstUniqChar(String s) {
        
    //  HashMap<Character,Integer> map = new HashMap<>();
        
       for(int i=0;i<s.length();i++){
             char ch = s.charAt(i);

          if(s.indexOf(ch) == s.lastIndexOf(ch)){
            return i;
          }

       }
       return -1;
        
    }
}

// we have need to traverse and check that letter is  present in the string then return index;