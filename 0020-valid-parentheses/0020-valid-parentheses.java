class Solution {
    public boolean isValid(String str) {
        Stack<Character> s = new Stack<>();

        for(int i = 0 ; i < str.length() ; i++) {
            char ch = str.charAt(i);

            if(ch == '(' || ch == '{' || ch == '[') {
                s.push(ch);
                continue;
            } else if(s.isEmpty()) {
                return false;
            }

            char top = s.peek();

            if((ch == '}' && top == '{') || (ch == ']' && top == '[') || (ch == ')' && top == '(')) {
                s.pop();
            } else if(ch == ')' || ch == ']' || ch == '}') {
                return false;
            }
        }
        return s.isEmpty();
    }
}