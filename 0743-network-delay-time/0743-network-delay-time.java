class Solution {

    class Pair {
        int time;
        int node;

        Pair(int time , int node) {
            this.time = time;
            this.node = node;
        }
    }

    public int networkDelayTime(int[][] times, int n, int src) {

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for(int i = 0 ; i <= n ; i++) {
            adj.add(new ArrayList<>());
        }

        for(int[] time : times) {
            int u = time[0];
            int v = time[1];
            int w = time[2];

            adj.get(u).add(new int[]{v , w});
        }

        int[] time = new int[n+1];
        Arrays.fill(time , Integer.MAX_VALUE);

        time[src] = 0;

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a , b) -> a.time - b.time
        );

        pq.offer(new Pair(0 , src));

        while(!pq.isEmpty()) {
            Pair p = pq.poll();

            int t = p.time;
            int node = p.node;

            if(t > time[node]) {
                continue;
            }

            for(int[] data : adj.get(node)) {
                int neighbour = data[0];
                int tm = data[1];

                if(t + tm < time[neighbour]) {
                    time[neighbour] = t + tm;
                    pq.offer(new Pair(t + tm , neighbour));
                }
            }
        }

        int maxTime = Integer.MIN_VALUE;

        for(int i = 1 ; i <= n ; i++) {
            if(time[i] == Integer.MAX_VALUE) {
                return -1;
            }

            if(time[i] > maxTime) {
                maxTime = time[i];
            }
        }

        return maxTime;

    }
}