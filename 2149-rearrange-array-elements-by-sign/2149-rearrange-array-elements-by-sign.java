class Solution {
    public int[] rearrangeArray(int[] nums) {
        Stack<Integer> s = new Stack<>();
        Queue<Integer> q = new LinkedList<>();

        for(int i = 0 ; i < nums.length ; i++) {
            int num = nums[i];

            // FIX 1: Only handle the initialization when the stack is empty.
            if(s.isEmpty()) {
                if (num > 0) {
                    s.push(num);
                    // FIX 4: If we pushed the first positive number, check if negative numbers 
                    // were queued up before it and pull one if needed.
                    if(!q.isEmpty() && ((q.peek() > 0 && s.peek() < 0) || (q.peek() < 0 && s.peek() > 0))) {
                        s.push(q.poll());
                    }
                } else {
                    q.offer(num);
                }
                continue;
            }

            // FIX 2: Replaced all instances of s.top() with s.peek()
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
            index--; // FIX 3: Decrement the index to populate the array backwards
        }

        return nums;
    }
}