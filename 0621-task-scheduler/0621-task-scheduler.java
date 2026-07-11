class Solution {
    class Pair {
        int freq;
        char ch;
        int time;

        Pair(int freq , int time , char ch) {
            this.freq = freq;
            this.time = time;
            this.ch = ch;
        }
    }
    public int leastInterval(char[] tasks, int n) {
        HashMap<Character , Integer> map = new HashMap<>();

        for(int i = 0 ; i < tasks.length ; i++) {
            char ch = tasks[i];
            if(map.containsKey(ch)) {
                map.put(ch , map.get(ch) + 1);
            } else {
                map.put(ch , 1);
            }
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a , b) -> b.freq - a.freq
        );

        for(Map.Entry<Character , Integer> entry : map.entrySet()) {
            pq.offer(new Pair(entry.getValue() , 0 , entry.getKey()));
        }

        Queue<Pair> q = new LinkedList<>();

        int time = 0;

        while(!pq.isEmpty() || !q.isEmpty()) {

            time++;

            if(!q.isEmpty() && q.peek().time == time) {
                pq.offer(q.poll());
            }

            if(!pq.isEmpty()) {
                Pair p = pq.poll();

                p.freq--;

                if(p.freq > 0) {
                    p.time = time + n + 1;
                    q.offer(p);
                }
            }
        }
        return time;
    }
}