class Solution {
    private void topologicalSort(ArrayList<ArrayList<Integer>> adj , int[] indegree) {
        Queue<Integer> q = new LinkedList<>();

        for(int i = 0 ; i < indegree.length ; i++) {
            if(indegree[i] == 0) {
                q.offer(i);
            }
        }

        while(!q.isEmpty()) {
            int p = q.poll();

            for(int i = 0 ; i < adj.get(p).size() ; i++) {
                int neighbour = adj.get(p).get(i);

                indegree[neighbour]--;

                if(indegree[neighbour] == 0) {
                    q.offer(neighbour);
                }
            }
        }
    }
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        int n = prerequisites.length;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0 ; i < numCourses ; i++) {
            adj.add(new ArrayList<>());
        }

        int[] indegree = new int[numCourses];

        for(int[] prerequisite : prerequisites) {
            int u = prerequisite[0];
            int v = prerequisite[1];

            adj.get(u).add(v);
            indegree[v]++;
        }

        topologicalSort(adj , indegree);

        for(int i = 0 ; i < indegree.length-1 ; i++) {
            if(indegree[i] != 0) {
                return false;
            }
        }
        return true;
    }
}