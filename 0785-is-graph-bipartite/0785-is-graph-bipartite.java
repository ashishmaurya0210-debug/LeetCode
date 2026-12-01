class Solution {
    private boolean bfs(int start, int[][] graph, int[] color) {
        Queue<Integer> q = new LinkedList<>();

        q.add(start);
        color[start] = 0;

        while(!q.isEmpty()) {
            int node = q.poll();
            for(int neighbour : graph[node]) {
                if(color[neighbour] == -1) {
                    color[neighbour] = 1 - color[node];
                    q.add(neighbour);
                } else if (color[neighbour] == color[node]) {
                    return false;
                }
            }
        }

        return true;
    }

    public boolean isBipartite(int[][] graph) {

        int V = graph.length;

        int[] color = new int[V];
        Arrays.fill(color, -1);

        for(int i = 0; i < V; i++) {
            if(color[i] == -1) {
                if(!bfs(i, graph, color)) {
                    return false;
                }
            }
        }

        return true;
    }
}
