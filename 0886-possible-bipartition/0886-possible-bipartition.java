class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int[] edge : dislikes) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] color = new int[n + 1];

        for(int i = 1; i <= n; i++) {
            if(color[i] == 0) {

                Queue<Integer> q = new LinkedList<>();
                q.offer(i);
                color[i] = 1;

                while(!q.isEmpty()) {
                    int node = q.poll();

                    for(int neighbor : adj.get(node)) {

                        if(color[neighbor] == 0) {
                            color[neighbor] = -color[node];
                            q.offer(neighbor);
                        }

                        else if(color[neighbor] == color[node]) {
                            return false;
                        }
                    }
                }
            }
        }

        return true;
    }
}

// class Solution {
//     public boolean possibleBipartition(int n, int[][] dislikes) {

//         boolean[] visited = new boolean[n + 1];

//         HashSet<Integer> setA = new HashSet<>();
//         HashSet<Integer> setB = new HashSet<>();

//         // Repeat until no new assignments are made
//         boolean changed = true;

//         while(changed) {
//             changed = false;

//             for(int i = 0; i < dislikes.length; i++) {

//                 int P1 = dislikes[i][0];
//                 int P2 = dislikes[i][1];

//                 if(visited[P1] && visited[P2]) {

//                     if(setA.contains(P1) && setA.contains(P2)) {
//                         return false;
//                     }

//                     if(setB.contains(P1) && setB.contains(P2)) {
//                         return false;
//                     }

//                 } 
//                 else if(visited[P1]) {

//                     if(setA.contains(P1)) {
//                         setB.add(P2);
//                     } else {
//                         setA.add(P2);
//                     }

//                     visited[P2] = true;
//                     changed = true;

//                 } 
//                 else if(visited[P2]) {

//                     if(setA.contains(P2)) {
//                         setB.add(P1);
//                     } else {
//                         setA.add(P1);
//                     }

//                     visited[P1] = true;
//                     changed = true;

//                 } 
//                 else {

//                     setA.add(P1);
//                     setB.add(P2);

//                     visited[P1] = true;
//                     visited[P2] = true;

//                     changed = true;
//                 }
//             }
//         }

//         // Handle people who have no dislike relationships
//         return true;
//     }
// }
