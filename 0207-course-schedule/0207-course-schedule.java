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

        for(int[] courses : prerequisites) {
            int course = courses[0];
            int prerequisite = courses[1];

            //direction is from b -> a
            //works here as there only true or false have to be returned
            //a->b also works here
            adj.get(prerequisite).add(course);

            indegree[course]++;
        }

        ArrayList<Integer> sorted = new ArrayList<>();

        topologicalSort(adj , indegree , sorted);

        return sorted.size() == numCourses;
    }
}