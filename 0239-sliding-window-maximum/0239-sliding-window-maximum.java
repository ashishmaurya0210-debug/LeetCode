class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n - k + 1];

        PriorityQueue<Integer> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(nums[b], nums[a])
            );

        int low = 0;
        int high = 0;
        int index = 0;

        while(high < n) {

            pq.offer(high);

            if(high - low + 1 == k) {
                while(!pq.isEmpty() && pq.peek() < low) {
                    pq.poll();
                }
                ans[index] = nums[pq.peek()];
                index++;

                low++;
            }
            high++;
        }
        return ans;
    }
}