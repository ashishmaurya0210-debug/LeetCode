class Solution {
    private void topologicalSort(ArrayList<ArrayList<Integer>> adj , int[] indegree) {
        Queue<Integer> q = new LinkedList<>();

        for(int i = 0 ; i < indegree.length ; i++) {
            if(indegree[i] == 0) {
                q.offer(i);
            }
        }

        while(!q.isEmpty()) {
            int course = q.poll();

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

        for(int[] prerequisite : prerequisites) {
            int course = prerequisite[0];
            int prereq =prerequisite[1];

            adj.get(prereq).add(course);

            indegree[course]++;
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