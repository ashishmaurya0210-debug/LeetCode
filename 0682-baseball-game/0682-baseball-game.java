class Solution {
    public int calPoints(String[] ops) {
        Stack<Integer> s = new Stack<>();

        for(int i = 0 ; i < ops.length ; i++) {
            String str = ops[i];
            char ch = str.charAt(0);

            if(ch == 'C') {
                if(!s.isEmpty()) {
                    s.pop();
                }
                continue;
            }

            if(ch == 'D') {
                if(!s.isEmpty()) {
                    int top = s.peek();
                    int newRecord = 2 * top;
                    s.push(newRecord);
                }
                continue;
            }

            if(ch == '+') {
                if(s.size() >= 2) {
                    int top = s.peek();
                    s.pop();
                    int nextTop = s.peek();

                    int newRecord = top + nextTop;

                    s.push(top);
                    s.push(newRecord);
                }
                continue;
            }

            s.push(Integer.parseInt(str));
        }

        int score = 0;

        while(!s.isEmpty()) {
            score += s.pop();
        }

        return score;
    }
}