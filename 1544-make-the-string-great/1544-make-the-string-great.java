class Solution {
    public String makeGood(String str) {
        Stack<Character> s = new Stack<>();

        for(int i = 0 ; i < str.length() ; i++) {
            char ch = str.charAt(i);

            if(!s.isEmpty() && Character.toLowerCase(s.peek()) == Character.toLowerCase(ch) && s.peek() != ch) {
                s.pop();
                continue;
            }

            s.push(ch);
        }

        StringBuilder sb = new StringBuilder();

        while(!s.isEmpty()) {
            sb.append(s.pop());
        }

        return sb.reverse().toString();
    }
}