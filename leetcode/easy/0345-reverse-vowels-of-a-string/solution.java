class Solution {
    public String reverseVowels(String s) {
        
         StringBuilder sb = new StringBuilder(s);

          int i=0;
          int j = sb.length()-1;

          while(i<j){
            char ch1=sb.charAt(i);
            char ch2 =sb.charAt(j);

            boolean v1 = (ch1 == 'a') || (ch1 == 'A') ||
                         (ch1 == 'e') || (ch1 == 'E') ||
                          (ch1 == 'i') || (ch1 == 'I') ||
                           (ch1 == 'o') || (ch1 == 'O') ||
                            (ch1 == 'u') || (ch1 == 'U');

            boolean v2 = (ch2 == 'a') || (ch2 == 'A') ||
                         (ch2 == 'e') || (ch2 == 'E') ||
                          (ch2 == 'i') || (ch2 == 'I') ||
                           (ch2 == 'o') || (ch2 == 'O') ||
                            (ch2 == 'u') || (ch2 == 'U');
          
          if(!v1){
            i++;
          }else if(!v2){
            j--;
          }else{

             char temp = sb.charAt(i);
             sb.setCharAt(i,sb.charAt(j));
             sb.setCharAt(j,temp);
             i++;
             j--;
          }
          }

          return sb.toString();

    }
}