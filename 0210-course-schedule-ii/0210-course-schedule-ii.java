class Solution {
    private void topologicalSort(ArrayList<ArrayList<Integer>> adj, int[] indegree, ArrayList<Integer> topoSort) {
        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < indegree.length; i++) {
            if(indegree[i] == 0) {
                q.add(i);
            }
        }

        while(!q.isEmpty()) {
            int course = q.poll();
            topoSort.add(course);

            for(int i = 0; i < adj.get(course).size(); i++) {
                int dependentCourse = adj.get(course).get(i);

                indegree[dependentCourse]--;

                if(indegree[dependentCourse] == 0) {
                    q.add(dependentCourse);
                }
            }
        }
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {

        int V = numCourses;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        int[] indegree = new int[V];

        for(int[] courses : prerequisites) {
            int course = courses[0];
            int prerequisite = courses[1];

            adj.get(prerequisite).add(course);
            indegree[course]++;
        }

        ArrayList<Integer> topoSort = new ArrayList<>();

        topologicalSort(adj, indegree, topoSort);

        if(topoSort.size() != V) {
            return new int[0];
        }

        int[] topoSorted = new int[V];

        for(int i = 0; i < V; i++) {
            topoSorted[i] = topoSort.get(i);
        }

        return topoSorted;
    }
}
