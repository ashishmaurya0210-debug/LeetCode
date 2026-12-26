class Solution {
    class Pair {
        int price;
        int kStops;
        int node;

        Pair(int price, int kStops, int node) {
            this.price = price;
            this.kStops = kStops;
            this.node = node;
        }
    }

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int[] flight : flights) {
            int u = flight[0];
            int v = flight[1];
            int price = flight[2];

            adj.get(u).add(new int[]{v, price});
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.price, b.price)
        );

        int[][] prices = new int[n][k + 2];

        for(int i = 0; i < n; i++) {
            Arrays.fill(prices[i], Integer.MAX_VALUE);
        }

        pq.offer(new Pair(0, 0, src));
        prices[src][0] = 0;

        while(!pq.isEmpty()) {
            Pair node = pq.poll();

            int price = node.price;
            int kStops = node.kStops;
            int currentNode = node.node;

            if(currentNode == dst) {
                return price;
            }

            if(kStops == k + 1) {
                continue;
            }

            if(price > prices[currentNode][kStops]) {
                continue;
            }

            for(int i = 0; i < adj.get(currentNode).size(); i++) {
                int[] current = adj.get(currentNode).get(i);

                int nextNode = current[0];
                int cost = current[1];

                if(price + cost < prices[nextNode][kStops + 1]) {
                    prices[nextNode][kStops + 1] = price + cost;

                    pq.offer(new Pair(price + cost, kStops + 1, nextNode));
                }
            }
        }

        return -1;
    }
}