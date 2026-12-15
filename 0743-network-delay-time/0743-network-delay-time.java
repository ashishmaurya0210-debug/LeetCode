class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for(int i = 0 ; i <= n ; i++) {
            adj.add(new ArrayList<>());
        }

        for(int[] node : times) {
            int u = node[0];
            int v = node[1];
            int wt = node[2];

            adj.get(u).add(new int[]{v , wt});
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a , b) -> Integer.compare(a[0] , b[0])
        );

        int[] time = new int[n+1];
        Arrays.fill(time , Integer.MAX_VALUE);

        time[k] = 0;
        pq.offer(new int[]{0 , k}); //{time , node}

        while(!pq.isEmpty()) {
            int[] cell = pq.poll();

            int distance = cell[0];
            int node = cell[1];

            if(distance > time[node]) {
                continue;
            }

            for(int[] adjCell : adj.get(node)) {
                int adjNode = adjCell[0];
                int adjTime = adjCell[1];

                if(time[node] + adjTime < time[adjNode]) {
                    time[adjNode] = time[node] + adjTime;
                    pq.offer(new int[]{time[node]+adjTime , adjNode});
                }

            }
        }

        int minTime = 0;

        //time[0] is already infinite
        for(int i = 1 ; i < n+1 ; i++) {
            if(time[i] == Integer.MAX_VALUE) {
                return -1;
            }

            minTime = Math.max(minTime , time[i]);
        }

        return minTime;
    }
}