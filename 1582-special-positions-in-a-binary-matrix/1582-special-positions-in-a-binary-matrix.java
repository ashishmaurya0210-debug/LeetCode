class Solution {
    public int numSpecial(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        boolean[][] rowCheck = new boolean[m][n];
        boolean[][] colCheck = new boolean[m][n];

        ArrayList<ArrayList<int[]>> coordinate = new ArrayList<>();

        // Check rows
        for(int i = 0; i < m; i++) {
            boolean first = false;
            ArrayList<int[]> list = new ArrayList<>();

            for(int j = 0; j < n; j++) {
                if(grid[i][j] == 1 && !first) {
                    list.add(new int[]{i, j});
                    first = true;
                } 
                else if(grid[i][j] == 1 && first) {
                    list.clear();
                    break;
                }
            }

            if(list.size() != 0) {
                coordinate.add(list);
            }
        }

        for(int i = 0; i < coordinate.size(); i++) {
            int[] cell = coordinate.get(i).get(0);

            int r = cell[0];
            int c = cell[1];

            rowCheck[r][c] = true;
        }

        coordinate.clear();

        // Check columns
        for(int i = 0; i < n; i++) {
            boolean first = false;
            ArrayList<int[]> list = new ArrayList<>();

            for(int j = 0; j < m; j++) {
                if(grid[j][i] == 1 && !first) {
                    list.add(new int[]{j, i});
                    first = true;
                } 
                else if(grid[j][i] == 1 && first) {
                    list.clear();
                    break;
                }
            }

            if(list.size() != 0) {
                coordinate.add(list);
            }
        }

        for(int i = 0; i < coordinate.size(); i++) {
            int[] cell = coordinate.get(i).get(0);

            int r = cell[0];
            int c = cell[1];

            colCheck[r][c] = true;
        }

        int specialPosition = 0;

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(rowCheck[i][j] && colCheck[i][j]) {
                    specialPosition++;
                }
            }
        }

        return specialPosition;
    }
}