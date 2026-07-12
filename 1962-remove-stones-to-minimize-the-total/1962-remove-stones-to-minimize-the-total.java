class Solution {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a , b) -> b - a
        );

        for(int i = 0 ; i < piles.length ; i++) {
            pq.offer(piles[i]);
        }

        while(k-- > 0) {
            int num = pq.poll();

            if(num % 2 != 0) {
                pq.offer((num/2)+1);
            } else {
                pq.offer(num/2);
            }
        }

        int stones = 0;

        while(!pq.isEmpty()) {
            stones = stones + pq.poll();
        }

        return stones;
    }
}