
class Solution {
    public String decodeString(String s) {

        Stack<Integer> numStack = new Stack<>();
        Stack<String> strStack = new Stack<>();

        StringBuilder curr = new StringBuilder();
        int num = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
            }

            else if (ch == '[') {
                numStack.push(num);
                strStack.push(curr.toString());

                num = 0;
                curr = new StringBuilder();
            }

            else if (ch == ']') {

                int count = numStack.pop();
                String prev = strStack.pop();

                StringBuilder temp = new StringBuilder(prev);

                for (int j = 0; j < count; j++) {
                    temp.append(curr);
                }

                curr = temp;
            }

            else {
                curr.append(ch);
            }
        }

        return curr.toString();
    }
}
