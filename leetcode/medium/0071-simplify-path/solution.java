class Solution {
    public String simplifyPath(String path) {

       
    
    Stack<String> st = new Stack<>();

    String[]arr = path.split("/");

    for(int i=0;i<arr.length;i++){
        if(arr[i].equals("") || arr[i].equals(".")){
            continue;
        }else if(arr[i].equals("..")){
            if(!st.isEmpty()){
                st.pop();
            }
        }else{
            st.push(arr[i]);
        }
    }

    StringBuilder ans = new StringBuilder();

      for (String dir : st) {
            ans.append("/");
            ans.append(dir);
        }

        if(ans.length() == 0){
            return "/";
        }
              return ans.toString();
    }
}


//   every path start with /
//   .represent current directory
//  ..  represent previous/ parent directory
//   // and /// are represent as single slash
//         