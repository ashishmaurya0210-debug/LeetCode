class Solution {
    public String removeDuplicates(String str) {
        Stack<Character> s = new Stack<>();

        for(int i = 0 ; i < str.length() ; i++) {
            char ch = str.charAt(i);

            if(!s.isEmpty() && s.peek() == ch) {
                s.pop();
                continue;
            }

            s.push(ch);
        }

        StringBuilder sb = new StringBuilder();
        // while(!s.isEmpty()) {
        //     sb.insert(0 , s.pop());
        // }

        while (!s.isEmpty()) {
            sb.append(s.pop());
        }

        return sb.reverse().toString();
    }
}