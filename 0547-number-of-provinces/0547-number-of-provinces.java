class Solution {
    private void dfs(ArrayList<ArrayList<Integer>> adj , int nodes , boolean[] visited) {
        visited[nodes] = true;

        for(int i = 0 ; i < adj.get(nodes).size() ; i++) {
            int neighbour = adj.get(nodes).get(i);

            if(!visited[neighbour]) {
                dfs(adj , neighbour , visited);
            }
        }
    }
    public int findCircleNum(int[][] nodes) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        int n = nodes.length;

        for(int i = 0 ; i < n ; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i = 0 ; i < n ; i++) {
            for(int j = 0 ; j < n ; j++) {
                if(nodes[i][j] == 1) {
                    if(i != j) {
                        adj.get(i).add(j);
                        adj.get(j).add(i);
                    }
                }
            }
        }

        boolean[] visited = new boolean[n];

        int province = 0;

        for(int i = 0 ; i < n ; i++) {
            if(!visited[i]) {
                province++;
                dfs(adj , i , visited);
            }
        }

        return province;
    }
}