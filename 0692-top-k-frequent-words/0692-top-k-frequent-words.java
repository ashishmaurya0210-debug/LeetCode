class Solution {
    class Pair {
        String key;
        int freq;

        Pair(int freq , String key) {
            this.freq = freq;
            this.key = key;
        }
    }

    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String , Integer> map = new HashMap<>();

        for(int i = 0 ; i < words.length ; i++) {
            String str = words[i];
            if(map.containsKey(str)) {
                map.put(str , map.get(str) + 1);
            } else {
                map.put(str , 1);
            }
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a , b) -> {
                if(a.freq == b.freq) {
                    return b.key.compareTo(a.key);
                }
                return a.freq - b.freq;
            }
        );

        for(Map.Entry<String , Integer> entry : map.entrySet()) {
            Pair p = new Pair(entry.getValue() , entry.getKey());

            if(pq.size() < k) {
                pq.offer(p);
            } else if(
                (p.freq > pq.peek().freq) || 
                (p.freq == pq.peek().freq && p.key.compareTo(pq.peek().key) < 0 )
                ) {
                pq.poll();
                pq.offer(p);
            }
        }

        List<String> Oami = new ArrayList<>();

        for(int i = k-1 ; i >= 0 ; i--) {
            Oami.add(pq.poll().key);
        }

        Collections.reverse(Oami);

        return Oami;
    }
}