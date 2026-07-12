class Solution {
    public int halveArray(int[] nums) {

        double sum = 0;

        PriorityQueue<Double> pq = new PriorityQueue<>(
            (a, b) -> Double.compare(b, a)
        );

        for (int num : nums) {
            sum += num;
            pq.offer((double) num);
        }

        double target = sum / 2.0;
        int operations = 0;

        while (sum > target) {
            double largest = pq.poll();

            sum -= largest / 2.0;

            operations++;

            pq.offer(largest / 2.0);
        }

        return operations;
    }
}