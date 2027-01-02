class Solution {
    public int countKConstraintSubstrings(String s, int k) {



             int ans =0;
          for(int i=0;i<s.length();i++){
                int count1=0;
                int count2=0;

                for(int j=i;j<s.length();j++){

                    if(s.charAt(j) == '0'){
                        count1++;
                    }else{
                        count2++;
                    }

                    if(count1 <=k || count2 <= k){
                         ans++;
                    }
                }
          }

          return ans;
    }
}

//  traverse and declare a count 
//  substring i,i+k; and store int the sub 
//  then check sub of 0 and 1 atmost k
//  then return count