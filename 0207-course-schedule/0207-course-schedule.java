class Solution {
    private void topologicalSort(ArrayList<ArrayList<Integer>> adj , int[] indegree , ArrayList<Integer> sorted) {
        Queue<Integer> q = new LinkedList<>();

        for(int i = 0 ; i < indegree.length ; i++) {
            if(indegree[i] == 0) {
                q.offer(i);
            }
        }

        while(!q.isEmpty()) {
            int course = q.poll();

            sorted.add(course);

            for(int i = 0 ; i < adj.get(course).size() ; i++) {
                int dependentCourse = adj.get(course).get(i);

                indegree[dependentCourse]--;

                if(indegree[dependentCourse] == 0) {
                    q.offer(dependentCourse);
                }
            }
        }
    }

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] indegree = new int[numCourses];

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0 ; i < numCourses ; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i = 0 ; i < prerequisites.length ; i++) {
            int course = prerequisites[i][0];
            int prerequisite = prerequisites[i][1];

            adj.get(prerequisite).add(course);

            indegree[course]++;
        }

        ArrayList<Integer> sorted = new ArrayList<>();

        topologicalSort(adj , indegree , sorted);

        return sorted.size() == numCourses;
    }
}