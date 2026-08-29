class Solution {
    private boolean dfs(ArrayList<ArrayList<Integer>> adj , int node , int destination , boolean[] visited) {
        if(node == destination) {
            return true;
        }

        visited[node] = true;

        for(int i = 0 ; i < adj.get(node).size() ; i++) {
            int neighbour = adj.get(node).get(i);

            if(!visited[neighbour]) {
                if(dfs(adj , neighbour , destination , visited)) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0 ; i < n ; i++) {
            adj.add(new ArrayList<>());
        }

        for(int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visited = new boolean[n];

        return dfs(adj , source , destination , visited);
    }
}