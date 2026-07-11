class Solution {

    class Pair {
        char ch;
        int freq;

        Pair(int freq, char ch) {
            this.freq = freq;
            this.ch = ch;
        }
    }

    public String reorganizeString(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            } else {
                map.put(ch, 1);
            }
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> {
                if (a.freq == b.freq) {
                    return a.ch - b.ch;
                }
                return b.freq - a.freq;
            }
        );

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            pq.add(new Pair(entry.getValue(), entry.getKey()));
        }

        StringBuilder sb = new StringBuilder();
        int seat = 0;

        while (!pq.isEmpty()) {

            Pair p = pq.poll();

            if (seat == 0 || sb.charAt(seat - 1) != p.ch) {

                sb.append(p.ch);
                seat++;

                p.freq--;

                if (p.freq > 0) {
                    pq.add(p);
                }

            } else {

                if (pq.isEmpty()) {
                    return "";
                }

                Pair p2 = pq.poll();

                sb.append(p2.ch);
                seat++;

                p2.freq--;

                if (p2.freq > 0) {
                    pq.add(p2);
                }

                pq.add(p);
            }
        }

        return sb.toString();
    }
}