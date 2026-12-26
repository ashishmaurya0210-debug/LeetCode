class Solution {
    class Pair {
        int price;
        int node;

        Pair(int node , int price) {
            this.node = node;
            this.price = price;
        }
    }

    class Info {
        int kStops;
        int node;
        int price;

        Info(int kStops , int node , int price) {
            this.kStops = kStops;
            this.node = node;
            this.price = price;
        }
    }

    public int findCheapestPrice(int n, int[][] flights, int src, int dest, int k) {
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();

        for(int i = 0 ; i < n ; i++) {
            adj.add(new ArrayList<>());
        }

        for(int[] flight : flights) {
            int u = flight[0];
            int v = flight[1];
            int price = flight[2];

            adj.get(u).add(new Pair(v, price));
        }

        Queue<Info> q = new LinkedList<>();

        int[] prices = new int[n];
        Arrays.fill(prices , Integer.MAX_VALUE);

        q.offer(new Info(0 , src , 0));
        prices[src] = 0;

        while(!q.isEmpty()) {
            Info currentNode = q.poll();

            int stop = currentNode.kStops;
            int node = currentNode.node;
            int price = currentNode.price;

            if(stop == k+1) {
                continue;
            }

            for(Pair neighbour : adj.get(node)) {
                int nextNode = neighbour.node;
                int cost = neighbour.price;

                if(price + cost < prices[nextNode] && stop <= k) {
                    prices[nextNode] = price + cost;
                    q.offer(new Info(stop + 1 , nextNode , price + cost));
                }
            }
        }
        
        if(prices[dest] == Integer.MAX_VALUE) {
            return -1;
        }

        return prices[dest];
    }
}