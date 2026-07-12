class Solution {
    public int scheduleCourse(int[][] courses) {
        
        Arrays.sort(courses, (a , b) -> a[1] - b[1]);

        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a , b) -> b - a
        );

        int time = 0;

        for(int[] course : courses) {
            int duration = course[0];
            int lastDay = course[1];

            time = time + duration;
            pq.offer(duration);

            if(time > lastDay) {
                time = time - pq.poll();
            }
        }

        return pq.size();
    }
}