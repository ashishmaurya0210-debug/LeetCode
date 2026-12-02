
class Solution {
    private int assignId(int[][] grid, int[][] island, int row, int col, int id, boolean[][] visit) {
        if(row < 0 || col < 0 || row >= grid.length ||
           col >= grid[0].length || visit[row][col] ||
           grid[row][col] == 0) {
            return 0;
        }

        island[row][col] = id;
        visit[row][col] = true;

        int area = 1;

        return area + assignId(grid, island, row - 1, col, id, visit)
                    + assignId(grid, island, row + 1, col, id, visit)
                    + assignId(grid, island, row, col + 1, id, visit)
                    + assignId(grid, island, row, col - 1, id, visit);
    }

    public int largestIsland(int[][] grid) {
        int n = grid.length;
        int maxLand = 0;
        boolean hasZero = false;

        HashMap<Integer, Integer> map = new HashMap<>();
        int id = 0;

        int[][] island = new int[n][n];

        boolean[][] visit = new boolean[n][n];

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] == 1 && !visit[i][j]) {
                    id++;

                    int area = assignId(grid, island, i, j, id, visit);
                    map.put(id, area);

                    // maxLand = Math.max(maxLand, area);
                }
            }
        }

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {

                if(grid[i][j] == 0) {
                    hasZero = true;

                    HashSet<Integer> set = new HashSet<>();

                    int area = 1;

                    int up = (i > 0) ? island[i - 1][j] : 0;
                    int down = (i < n - 1) ? island[i + 1][j] : 0;
                    int left = (j > 0) ? island[i][j - 1] : 0;
                    int right = (j < n - 1) ? island[i][j + 1] : 0;

                    if(up != 0 && set.add(up)) {
                        area += map.get(up);
                    }

                    if(down != 0 && set.add(down)) {
                        area += map.get(down);
                    }

                    if(left != 0 && set.add(left)) {
                        area += map.get(left);
                    }

                    if(right != 0 && set.add(right)) {
                        area += map.get(right);
                    }

                    maxLand = Math.max(maxLand, area);
                }
            }
        }

        if(!hasZero) {
            return n * n;
        }

        return maxLand;
    }
}
