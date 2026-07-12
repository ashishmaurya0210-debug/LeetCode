class Solution {
    int MOD = 1000000007;
    public int maximumProduct(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue();

        for(int i = 0 ; i < nums.length ; i++) {
            pq.offer(nums[i]);
        }

        int index = 0;
        while(!pq.isEmpty() && index < k) {
            pq.offer(pq.poll() + 1);
            index++;
        }

        long ans = 1;

        while(!pq.isEmpty()) {
            ans = (ans * pq.poll())% MOD;
        }

        return (int)(ans % MOD);
    }
}