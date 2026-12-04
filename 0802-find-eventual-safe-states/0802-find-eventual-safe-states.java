class Solution {
    private boolean dfs(int[][] graph , int node , boolean[] visited , boolean[] pathVisited , boolean[] check) {
        visited[node] = true;
        pathVisited[node] = true;
        check[node] = false;

        for(int i = 0 ; i < graph[node].length ; i++) {
            int neighbour = graph[node][i];

            if(!visited[neighbour]) {
                if(dfs(graph , neighbour , visited , pathVisited , check)) {
                    return true;
                }
            } else if(pathVisited[neighbour]) {
                return true;
            }
        }

        check[node] = true;
        pathVisited[node] = false;

        return false;
    }

    public List<Integer> eventualSafeNodes(int[][] graph) {
        int V = graph.length;

        boolean[] visited = new boolean[V];
        boolean[] pathVisited = new boolean[V];
        boolean[] check = new boolean[V];

        for(int i = 0 ; i < V ; i++) {
            if(!visited[i]) {
                dfs(graph , i , visited , pathVisited , check);
            }
        }

        List<Integer> safeNodes = new ArrayList<>();

        for(int i = 0 ; i < V ; i++) {
            if(check[i]) {
                safeNodes.add(i);
            }
        }

        return safeNodes;
    }
}