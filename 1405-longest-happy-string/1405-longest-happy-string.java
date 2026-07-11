class Solution {

    class Pair {
        int freq;
        char ch;

        Pair(int freq, char ch) {
            this.freq = freq;
            this.ch = ch;
        }
    }

    public String longestDiverseString(int a, int b, int c) {

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (x, y) -> y.freq - x.freq
        );

        if (a > 0) {
            pq.offer(new Pair(a, 'a'));
        }

        if (b > 0) {
            pq.offer(new Pair(b, 'b'));
        }

        if (c > 0) {
            pq.offer(new Pair(c, 'c'));
        }

        StringBuilder sb = new StringBuilder();

        while (!pq.isEmpty()) {

            Pair first = pq.poll();

            int len = sb.length();

            if (len >= 2 &&
                sb.charAt(len - 1) == first.ch &&
                sb.charAt(len - 2) == first.ch) {

                if (pq.isEmpty()) {
                    break;
                }

                Pair second = pq.poll();

                sb.append(second.ch);
                second.freq--;

                if (second.freq > 0) {
                    pq.offer(second);
                }

                pq.offer(first);
            }
            else {

                sb.append(first.ch);
                first.freq--;

                if (first.freq > 0) {
                    pq.offer(first);
                }
            }
        }

        return sb.toString();
    }
}

// class Solution {
//     class Pair {
//         int freq;
//         char ch;
//         int length;

//         Pair(int freq , char ch , int length) {
//             this.freq = freq;
//             this.ch = ch;
//             this.length = length;
//         }
//     }

//     public String longestDiverseString(int a, int b, int c) {
//         PriorityQueue<Pair> pq = new PriorityQueue<>(
//             (a , b) -> b.freq - a.freq;
//         );

//         if(a != 0) {
//             pq.offer(new Pair(a , 'a' , 0));
//         }

//         if(b != 0) {
//             pq.offer(new Pair(b , 'b' , 0));
//         }

//         if(c != 0) {
//             pq.offer(new Pair(c , 'c' , 0));
//         }

//         Queue<Pair> q = new LinkedList<>();

//         StringBuilder sb = new StringBuilder();

//         while(!pq.isEmpty() || !q.isEmpty()) {

//             if(!q.isEmpty() && sb.length() > q.peek().length) {
//                 pq.offer(q.poll());
//             }

//             if(!pq.isEmpty()) {
//                 Pair p = pq.poll();

//                 p.freq--;
//                 p.length++;
//                 sb.append(p.ch);

//                 if(freq > 0 && p.len % 2 == 0) {
//                     q.offer(p);
//                 } else {
//                     pq.offer(p)
//                 }
//             }

//             if(pq.size() <= 1) {
//                 return sb.toString();
//             }
//         }
//         return new String<>("");
//     }
// }