class Solution {
    public int[] rearrangeArray(int[] nums) {
        Stack<Integer> s = new Stack<>();
        Queue<Integer> q = new LinkedList<>();

        for(int i = 0 ; i < nums.length ; i++) {
            int num = nums[i];

            if(s.isEmpty()) {
                if (num > 0) {
                    s.push(num);
                    
                    if(!q.isEmpty() && ((q.peek() > 0 && s.peek() < 0) || (q.peek() < 0 && s.peek() > 0))) {
                        s.push(q.poll());
                    }
                } else {
                    q.offer(num);
                }
                continue;
            }

            if(!s.isEmpty() && ((s.peek() > 0 && num > 0) || (s.peek() < 0 && num < 0))) {
                q.offer(num);
                continue;
            } else if(!s.isEmpty() && ((s.peek() > 0 && num < 0) || (s.peek() < 0 && num > 0))) {
                s.push(num);

                if(!q.isEmpty() && ((q.peek() > 0 && s.peek() < 0) || (q.peek() < 0 && s.peek() > 0))) {
                    s.push(q.poll());
                }
            }
        }

        int index = nums.length - 1;
        
        while(!s.isEmpty()) {
            nums[index] = s.pop();
            index--;
        }

        return nums;
    }
}