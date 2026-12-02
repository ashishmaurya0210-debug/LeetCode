
class Solution {

    private void dfs(int[][] heights, boolean[][] visited,
                     int row, int col, int prevHeight) {

        int n = heights.length;
        int m = heights[0].length;

        if(row < 0 || col < 0 || row >= n || col >= m) {
            return;
        }

        if(visited[row][col] || heights[row][col] < prevHeight) {
            return;
        }

        visited[row][col] = true;

        dfs(heights, visited, row + 1, col, heights[row][col]);
        dfs(heights, visited, row - 1, col, heights[row][col]);
        dfs(heights, visited, row, col + 1, heights[row][col]);
        dfs(heights, visited, row, col - 1, heights[row][col]);
    }

    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        int n = heights.length;
        int m = heights[0].length;

        boolean[][] pacific = new boolean[n][m];
        boolean[][] atlantic = new boolean[n][m];

        // Pacific DFS
        for(int i = 0; i < n; i++) {
            dfs(heights, pacific, i, 0, heights[i][0]);
        }

        for(int j = 0; j < m; j++) {
            dfs(heights, pacific, 0, j, heights[0][j]);
        }

        // Atlantic DFS
        for(int i = 0; i < n; i++) {
            dfs(heights, atlantic, i, m - 1, heights[i][m - 1]);
        }

        for(int j = 0; j < m; j++) {
            dfs(heights, atlantic, n - 1, j, heights[n - 1][j]);
        }

        List<List<Integer>> result = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {

                if(pacific[i][j] && atlantic[i][j]) {
                    result.add(Arrays.asList(i, j));
                }
            }
        }

        return result;
    }
}
