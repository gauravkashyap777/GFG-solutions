class Solution {
    public boolean wordPattern(String pattern, String s) {

        HashMap<Character, String> map = new HashMap<>();
        HashMap<String, Character> map1 = new HashMap<>();

        String[] words = s.split(" ");

        if (pattern.length() != words.length) {
            return false;
        }
        for (int i = 0; i < pattern.length(); i++) {

            char a = pattern.charAt(i);
            String b = words[i];

            if (map.containsKey(a) && !map.get(a).equals(b)) {
                return false;
            }

            if (map1.containsKey(b) && map1.get(b) != a) {
                return false;
            }
            map.put(a, b);
            map1.put(b, a);
        }
        return true;
    }
}