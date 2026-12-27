class Solution {
    public int divisorSubstrings(int num, int k) {

        int count = 0;

        String nums = Integer.toString(num);

        for (int i = 0; i <= nums.length() - k; i++) {
            int sub = Integer.parseInt(nums.substring(i, i + k));

            if (sub != 0 && num % sub == 0) {
                count++;
            }
        }
        return count;
    }
}

// num  and k is given  
// traverse from begining
// num % 10 with length according to k
// after check that is divisor of num
// again move that no
//  find the beauty of no
