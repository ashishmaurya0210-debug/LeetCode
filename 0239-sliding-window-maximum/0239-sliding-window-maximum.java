
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq = new LinkedList<>();

        for(int i = 0; i < k; i++) {
            while(!dq.isEmpty() && nums[dq.peekLast()] < nums[i]) {
                dq.pollLast();
            }

            dq.offerLast(i);
        }

        int[] ans = new int[nums.length - k + 1];

        ans[0] = nums[dq.peekFirst()];

        int left = 1;
        int right = k;

        while(right < nums.length) {

            if(!dq.isEmpty() && dq.peekFirst() < left) {
                dq.pollFirst();
            }

            while(!dq.isEmpty() && nums[dq.peekLast()] < nums[right]) {
                dq.pollLast();
            }

            dq.offerLast(right);

            ans[left] = nums[dq.peekFirst()];

            left++;
            right++;
        }

        return ans;
    }
}
