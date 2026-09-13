class Solution {
    class Pair {
        char ch;
        int freq;

        Pair(char ch , int freq) {
            this.ch = ch;
            this.freq = freq;
        }
    }

    public String removeDuplicates(String str , int k) {
        Stack<Pair> s = new Stack<>();

        for(int i = 0 ; i < str.length() ; i++) {
            char ch = str.charAt(i);

            if(!s.isEmpty() && s.peek().ch == ch && s.peek().freq == k-1) {
                s.pop();
                continue;
            }

            if(!s.isEmpty() && s.peek().ch == ch) {
                int freq = s.peek().freq;
                s.pop();
                s.push(new Pair(ch , freq + 1));
            } else {
                s.push(new Pair(ch , 1));
            }
        }

        StringBuilder sb = new StringBuilder();

        while(!s.isEmpty()) {
            int freq = s.peek().freq;
            char ch = s.peek().ch;
            for(int i = 0 ; i < freq ; i++) {
                sb.append(ch);
            }
            s.pop();
        }

        return sb.reverse().toString();
    }
}