class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> s = new Stack<>();
        
        int n = nums.length;

        int[] ans = new int[n];

        for(int i = 2*n-1 ; i>= 0 ; i--) {
            int index = i % n;

            while(!s.isEmpty() && s.peek() <= nums[index]) {
                s.pop();
            }

            if(s.isEmpty()) {
                ans[index] = -1;
            } else {
                ans[index] = s.peek();
            }

            s.push(nums[index]);
        }

        return ans;
    }
}