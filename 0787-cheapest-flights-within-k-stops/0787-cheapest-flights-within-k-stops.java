class Solution {
    class Pair {
        int node;
        int price;

        Pair(int node, int price) {
            this.node = node;
            this.price = price;
        }
    }

    class Tuple {
        int kStops;
        int node;
        int price;

        Tuple(int kStops, int node, int price) {
            this.kStops = kStops;
            this.node = node;
            this.price = price;
        }
    }

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int K) {
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        int m = flights.length;

        for(int[] flight : flights) {
            int u = flight[0];
            int v = flight[1];
            int price = flight[2];

            adj.get(u).add(new Pair(v, price));
        }

        Queue<Tuple> q = new LinkedList<>();

        q.add(new Tuple(0, src, 0));

        int[] prices = new int[n];
        Arrays.fill(prices, Integer.MAX_VALUE);
        prices[src] = 0;

        while(!q.isEmpty()) {
            Tuple currNode = q.poll();

            int stops = currNode.kStops;
            int node = currNode.node;
            int price = currNode.price;

            if(stops > K) {
                continue;
            }

            for(Pair neighbour : adj.get(node)) {
                int adjNode = neighbour.node;
                int cost = neighbour.price;

                if(price + cost < prices[adjNode] && stops <= K) {
                    prices[adjNode] = price + cost;

                    q.add(new Tuple(stops + 1, adjNode, price + cost));
                }
            }
        }

        if(prices[dst] == Integer.MAX_VALUE) {
            return -1;
        }

        return prices[dst];
    }
}