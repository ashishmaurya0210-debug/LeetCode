class Solution {

    class Pair {
        int profit;
        int capital;

        Pair(int profit , int capital) {
            this.capital = capital;
            this.profit = profit;   
        }
    }

    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {

        ArrayList<Pair> Oami = new ArrayList<>();

        for(int i = 0 ; i < capital.length ; i++) {
            Oami.add(new Pair(profits[i] , capital[i]));
        }

        Collections.sort(Oami, (a, b) -> a.capital - b.capital);

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> b.profit - a.profit
        );

        int index = 0;
        while(k-- > 0) {
            while(index < Oami.size() && Oami.get(index).capital <= w) {
                pq.offer(Oami.get(index));
                index++;
            }

            if(pq.isEmpty()) {
                break;
            }

            w = w + pq.poll().profit;
        }
        return w;
    }
}

// class Solution {
//     class Pair {
//         int profit;
//         int capital;

//         Pair(int profit , int capital) {
//             this.profit = profit;
//             this.capital = capital;
//         }
//     }
//     public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {

//         PriorityQueue<Pair> pq = new PriorityQueue(
//             (a , b) -> b.profit - a.profit;
//         );

//         for(int i = 0 ; i < capital.length ; i++) {
//             pq.offer(new Pair(profits[i] , capital[i]));
//         }

//         Queue<Pair> q = new LinkedList<>();

//         while(!pq.isEmpty() || !q.isEmpty()) {
//             while(!q.isEmpty()) {
//                 pq.offer(q.poll());
//             }

//             while(!pq.isEmpty()) {
//                 Pair p = pq.poll();

//                 if(p.capital > w) {
//                     q.offer(p);
//                 } else {
//                     w = w + p.profit;
//                 }
//             }
//         }
//     }
// }