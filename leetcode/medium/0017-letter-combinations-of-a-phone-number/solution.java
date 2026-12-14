class Solution {
    public List<String> letterCombinations(String digits) {

       ArrayList<String> ans = new ArrayList<>();
       
       if(digits.length() == 0){
        return ans;
       }
          

       String[] letter = {
        "", "", "abc", "def","ghi","jkl","mno","pqrs","tuv", "wxyz"
       };

       backtrack(digits,0,"",letter,ans);

       return ans;
    }
     
               

    public void backtrack(String digits,int index,String current,String[] letter,
                               List<String> ans){

                                if(index == digits.length()){
                                    ans.add(current);
                                    return;
                                }


                int digit = digits.charAt(index) - '0';
                String s = letter[digit];

                for(int i=0;i<s.length();i++){
                    backtrack(digits,index+1, current+s.charAt(i),letter,ans);
                }
                               
                 
        
    }
}