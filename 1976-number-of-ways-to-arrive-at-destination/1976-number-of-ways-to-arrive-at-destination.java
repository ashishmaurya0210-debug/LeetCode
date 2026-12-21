
class Solution {
    class Pair {
        int node;
        long dist;

        Pair(int node, long dist) {
            this.node = node;
            this.dist = dist;
        }
    }

    public int countPaths(int n, int[][] roads) {
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int[] road : roads) {
            int u = road[0];
            int v = road[1];
            int wt = road[2];

            adj.get(u).add(new Pair(v, wt));
            adj.get(v).add(new Pair(u, wt));
        }

        long[] dist = new long[n];
        int[] ways = new int[n];

        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a.dist, b.dist)
        );

        dist[0] = 0;
        ways[0] = 1;

        pq.offer(new Pair(0, 0));

        int mod = 1000000007;

        while(!pq.isEmpty()) {
            Pair curr = pq.poll();

            int node = curr.node;
            long d = curr.dist;

            if(d > dist[node]) {
                continue;
            }

            for(Pair neighbor : adj.get(node)) {
                int adjNode = neighbor.node;
                long newDist = d + neighbor.dist;

                if(newDist < dist[adjNode]) {
                    dist[adjNode] = newDist;
                    ways[adjNode] = ways[node];

                    pq.offer(new Pair(adjNode, newDist));
                }
                else if(newDist == dist[adjNode]) {
                    ways[adjNode] = (ways[adjNode] + ways[node]) % mod;
                }
            }
        }

        return ways[n - 1];
    }
}
