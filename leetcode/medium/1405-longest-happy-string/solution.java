class Solution {
    public String longestDiverseString(int a, int b, int c) {
       
    //    Scanner scanner = new Scanner(System.in);
    //    String s = scanner.next();
       
    //     HashSet<Character> set = new HashSet<>();
    //     for(int i=0;i<s.length();i++){
    //       set.contains('a','b','c');
              
    //     }
    //        if(set.contains("aaa","bbb","ccc"))  {
    //             return false;
    //        }                                                                       
           
        StringBuilder sb = new StringBuilder();
       

while (a > 0 || b > 0 || c > 0) {

    int n = sb.length();

    if (a > 0 && a >= b && a >= c &&
        !(n >= 2 && sb.charAt(n-1) == 'a' && sb.charAt(n-2) == 'a')) {

        sb.append('a');
        a--;

    } 
    else if (b > 0 && b >= a && b >= c &&
        !(n >= 2 && sb.charAt(n-1) == 'b' && sb.charAt(n-2) == 'b')) {

        sb.append('b');
        b--;

    }
    else if (c > 0 &&
        !(n >= 2 && sb.charAt(n-1) == 'c' && sb.charAt(n-2) == 'c')) {

        sb.append('c');
        c--;

    }
    else if (a > 0 &&
        !(n >= 2 && sb.charAt(n-1) == 'a' && sb.charAt(n-2) == 'a')) {

        sb.append('a');
        a--;

    }
    else if (b > 0 &&
        !(n >= 2 && sb.charAt(n-1) == 'b' && sb.charAt(n-2) == 'b')) {

        sb.append('b');
        b--;

    }
    else {
        break;
    }
}

return sb.toString();

            
    } 
}



// take input of string s
//  take a hashset for store unique element
//  traverse
// check if set.contains('a','b','c')
//  if like aaaa then return false