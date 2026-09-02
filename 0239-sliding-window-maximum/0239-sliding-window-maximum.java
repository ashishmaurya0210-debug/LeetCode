class Solution {
    class Pair {
        int num;
        int index;

        Pair(int num , int index) {
            this.num = num;
            this.index = index;
        }
    }

    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a , b) -> b.num - a.num
        );

        int[] ans = new int[nums.length - k + 1];
        int index = 0;

        for(int i = 0 ; i < k ; i++) {
            pq.offer(new Pair(nums[i] , i));
        }

        ans[index++] = pq.peek().num;

        for(int i = k ; i < nums.length ; i++) {
            pq.offer(new Pair(nums[i] , i));

            while(pq.peek().index < i - k + 1) {
                pq.poll();
            }

            ans[index++] = pq.peek().num;
        }

        return ans;
    }
}