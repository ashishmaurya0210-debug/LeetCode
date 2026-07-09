class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int i = 0 ; i < stones.length ; i++) {
            pq.add(stones[i]);
        }

        while(!pq.isEmpty() && pq.size() > 1) {
            int el1 = pq.remove();
            int el2 = pq.remove();

            if(el1 == el2) {
                continue;
            }

            pq.add(el1 - el2);
        }
        if(pq.isEmpty()) {
            return 0;
        }
        
        return pq.peek();
    }
}