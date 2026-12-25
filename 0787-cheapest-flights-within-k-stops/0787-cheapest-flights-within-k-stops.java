class Solution {
    class Pair {
        int price;
        int node;
        int flights;

        Pair(int price, int node, int flights) {
            this.price = price;
            this.node = node;
            this.flights = flights;
        }
    }

    public int findCheapestPrice(int n, int[][] flights,
                                 int src, int dst, int k) {

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int[] flight : flights) {
            int from = flight[0];
            int dest = flight[1];
            int price = flight[2];

            adj.get(from).add(new int[]{dest, price});
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.price, b.price)
        );

        int[][] prices = new int[n][k + 2];

        for(int[] row : prices) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        pq.offer(new Pair(0, src, 0));
        prices[src][0] = 0;

        while(!pq.isEmpty()) {
            Pair node = pq.poll();

            int price = node.price;
            int currentNode = node.node;
            int used = node.flights;

            if(price > prices[currentNode][used]) {
                continue;
            }

            if(currentNode == dst) {
                return price;
            }

            if(used == k + 1) {
                continue;
            }

            for(int i = 0; i < adj.get(currentNode).size(); i++) {

                int[] neighbour = adj.get(currentNode).get(i);

                int nextNode = neighbour[0];
                int nextPrice = neighbour[1];

                int newPrice = price + nextPrice;

                if(newPrice < prices[nextNode][used + 1]) {

                    prices[nextNode][used + 1] = newPrice;

                    pq.offer(new Pair(newPrice, nextNode, used + 1));
                }
            }
        }

        return -1;
    }
}