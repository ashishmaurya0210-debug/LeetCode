class Solution {
    public void topologicalSort(ArrayList<ArrayList<Integer>> adj , int[] indegree , ArrayList<Integer> result) {
        Queue<Integer> q = new LinkedList<>();
        
        for(int i = 0 ; i < indegree.length ; i++) {
            if(indegree[i] == 0) {
                q.add(i);
            }
        }
        
        while(!q.isEmpty()) {
            int node = q.poll();
            result.add(node);
            
            for(int i = 0 ; i < adj.get(node).size() ; i++) {
                int neighbour = adj.get(node).get(i);
                
                indegree[neighbour]--;
                
                if(indegree[neighbour] == 0) {
                    q.add(neighbour);
                }
            }
        }
    }

    public List<Integer> eventualSafeNodes(int[][] graph) {
        int V = graph.length;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        int[] indegree = new int[V];

        for(int i = 0 ; i < V ; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i = 0 ; i < V ; i++) {
            for(int j = 0 ; j < graph[i].length ; j++) {
                int neighbour = graph[i][j];

                adj.get(neighbour).add(i);
                indegree[i]++;
            }
        }

        ArrayList<Integer> topoSort = new ArrayList<>();

        topologicalSort(adj , indegree , topoSort);

        Collections.sort(topoSort);

        return topoSort;
    }
}