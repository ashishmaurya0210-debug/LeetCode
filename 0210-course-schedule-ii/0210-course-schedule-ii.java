class Solution {
    private int topologicalSort(ArrayList<ArrayList<Integer>> adj , int[] indegree , int[] sorted) {
        Queue<Integer> q = new LinkedList<>();

        for(int i = 0 ; i < indegree.length ; i++) {
            if(indegree[i] == 0) {
                q.offer(i);
            }
        }

        int index = 0;

        while(!q.isEmpty()) {
            int course = q.poll();

            sorted[index] = course;
            index++;

            for(int i = 0 ; i < adj.get(course).size() ; i++) {
                int dependentCourse = adj.get(course).get(i);

                indegree[dependentCourse]--;

                if(indegree[dependentCourse] == 0) {
                    q.offer(dependentCourse);
                }
            }
        }

        return index;
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {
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

        int[] sorted = new int[numCourses];

        int count = topologicalSort(adj , indegree , sorted);

        if(count != numCourses) {
            return new int[0];
        }

        return sorted;
    }
}