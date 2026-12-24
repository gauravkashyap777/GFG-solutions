class Solution {
    public int countGoodSubstrings(String s) {

        int n = s.length();

        if (n < 3) {
            return 0;
        }
        int count = 0;
        char a = s.charAt(0);
        char b = s.charAt(1);
        char c = s.charAt(2);

        for (int i = 2; i < n; i++) {

            if (a != b && b != c && c != a) {
                count++;

            }
            a = b;
            b = c;

            if(i+1<n){
                c = s.charAt(i+1);
            }

        }

        return count;

    }
}