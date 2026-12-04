class Solution {
    public String convertToTitle(int columnNumber) {
         
          StringBuilder sb = new StringBuilder();

          while(columnNumber > 0){
            int r = (columnNumber-1)%26;
            sb.append((char)(r+'A'));
             columnNumber = (columnNumber-1)/26;
          }
             return sb.reverse().toString();
    }
}

// problem name excel sheet column title
// means given character and convert into number form