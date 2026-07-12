class Solution {
    class Pair {
        int num;
        int index;

        Pair(int num , int index) {
            this.num = num;
            this.index = index;
        }
    }

    public String[] findRelativeRanks(int[] score) {

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a , b) -> b.num -a.num
        );

        for(int i = 0 ; i < score.length ; i++) {
            pq.offer(new Pair(score[i] , i));
        }

        int rank = 0;

        String[] str = new String[score.length];

        while(!pq.isEmpty()) {
            Pair p = pq.poll();

            rank++;

            if(rank == 1) {
                str[p.index] = "Gold Medal";
            } else if(rank == 2) {
                str[p.index] = "Silver Medal";
            } else if(rank == 3) {
                str[p.index] = "Bronze Medal";
            } else {
                String s = String.valueOf(rank);
                str[p.index] = s;
            }
        }
        return str;
    }
}