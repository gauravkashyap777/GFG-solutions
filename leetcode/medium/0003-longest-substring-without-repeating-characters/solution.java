class Solution {
    public int lengthOfLongestSubstring(String s) {

        // HashSet<Character> set = new HashSet<>();
        // int count = 0;
        // int max = 0;
        // int left =0;
        // for (int i = 0; i < s.length(); i++) {
        //     char ch = s.charAt(i);
        //     if (!set.contains(ch)) {
        //         set.add(ch);
        //         count++;
        //     }else{
        //         while(set.contains(ch)){
        //             char remove = s.charAt(left);
        //             set.remove(remove);
        //             left++;
        //             count--;
        //            // count++;
        //         }
        //         set.add(ch);
        //         count++;
        //     }

        //         if (count > max) {
        //             max = count;
        //         }

        // }

        // return max;

        HashSet<Character> set = new HashSet<>();

        int count = 0;
        int max = 0;
        int left = 0;


        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (!set.contains(ch)) {
                set.add(ch);
                count++;
            } else {
                while (set.contains(ch)) {
                    char remove = s.charAt(left);
                    set.remove(remove);
                    left++;
                    count--;
                }
                set.add(ch);
                count++;
            }

            if (count > max) {
                max = count;
            }
        }

        return max;

    }
}

// longest substring without repeating character
// 1.  use hashmap for store unique value
// 2. traverse using for loop and take one one character for like char ch = s.charAt(i)
// 3. again use for loop and add in set of hashset
// 4. again for loop for count and return count 