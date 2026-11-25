class Solution {
    private void dfs(ArrayList<ArrayList<Integer>> list , int node , boolean[] visited) {
        visited[node] = true;

        for(int i = 0 ; i < list.get(node).size() ; i++) {
            int neighbour = list.get(node).get(i);

            if(!visited[neighbour]) {
                dfs(list , neighbour , visited);
            }
        }
    }

    public int findCircleNum(int[][] grid) {
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        int n = grid.length;

        for(int i = 0 ; i < n ; i++) {
            list.add(new ArrayList<>());
        }

        for(int row = 0 ; row < n ; row++) {
            for(int col = 0 ; col < n ; col++) {
                if(grid[row][col] == 1) {
                    if(row != col) {
                        list.get(row).add(col);
                        list.get(col).add(row);
                        grid[row][col] = 0;
                        grid[col][row] = 0;
                    }
                }
            }
        }

        boolean[] visited = new boolean[n];

        int provinces = 0;

        for(int i = 0 ; i < n ; i++) {
            if(!visited[i]) {
                dfs(list , i , visited);
                provinces++;
            }
        }

        return provinces;

    }
}