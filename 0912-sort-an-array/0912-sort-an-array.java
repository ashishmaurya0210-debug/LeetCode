class Solution {
    public int[] sortArray(int[] nums) {
        PriorityQueue<Integer> pq = new PriorityQueue();

        for(int i = 0 ; i < nums.length ; i++) {
            pq.offer(nums[i]);
        }

        int index = 0;
        while(!pq.isEmpty()) {
            nums[index++] = pq.poll();
        }

        return nums;
    }
}