class Solution {
    class Pair {
        int x;
        int y;
        int distance;

        Pair(int x, int y) {
            this.x = x;
            this.y = y;
            this.distance = x * x + y * y;
        }
    }

    public int[][] kClosest(int[][] points, int k) {

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> b.distance - a.distance   // Max Heap
        );

        for (int i = 0; i < points.length; i++) {

            Pair p = new Pair(points[i][0], points[i][1]);

            if (pq.size() < k) {
                pq.offer(p);
            } else if (p.distance < pq.peek().distance) {
                pq.poll();
                pq.offer(p);
            }
        }

        int[][] ans = new int[k][2];

        for (int i = k - 1; i >= 0; i--) {
            Pair p = pq.poll();
            ans[i][0] = p.x;
            ans[i][1] = p.y;
        }

        return ans;
    }
}