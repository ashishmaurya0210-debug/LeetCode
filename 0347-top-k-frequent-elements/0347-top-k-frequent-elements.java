class Solution {
    class Pair {
        int key;
        int frequency;

        Pair(int frequency , int key) {
            this.frequency = frequency;
            this.key = key;
        }
        
    }
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer , Integer> map = new HashMap<>();

        for(int i = 0 ; i < nums.length ; i++) {
            int num = nums[i];
            if(map.containsKey(num)) {
                map.put(num , map.get(num)+1);
            } else {
                map.put(num , 1);
            }
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a , b) -> {
                if(a.frequency == b.frequency) {
                    return a.key - b.key;
                }
                return a.frequency - b.frequency;
                // return a.key.compareTo(b.key); //compare to function only for strings
            }
        );

        for(Map.Entry<Integer , Integer> entry : map.entrySet()) {
            Pair p = new Pair(entry.getValue() , entry.getKey());

            if(pq.size() < k) {
                pq.offer(p);
            } else if(p.frequency > pq.peek().frequency) {
                pq.poll();
                pq.offer(p);
            }
        }

        int[] ans = new int[k];

        for(int i = k-1 ; i >= 0 ; i--) {
            ans[i] = pq.poll().key;
        }

        return ans;


    }
}