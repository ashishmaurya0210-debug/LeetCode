import java.util.*;

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n - k + 1];

        Deque<Integer> dq = new ArrayDeque<>();

        int high = 0;
        int index = 0;

        while(high < n) {
            if(!dq.isEmpty() && dq.peekFirst() <= high - k) {
                dq.pollFirst();
            }

            while(!dq.isEmpty() && nums[dq.peekLast()] <= nums[high]) {
                dq.pollLast();
            }

            dq.offerLast(high);

            if(high >= k - 1) {
                ans[index] = nums[dq.peekFirst()];
                index++;
            }
            high++;
        }
        return ans;
    }
}