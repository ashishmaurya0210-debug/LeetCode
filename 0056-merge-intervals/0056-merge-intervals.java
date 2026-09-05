class Solution {
    public int[][] merge(int[][] grid) {

        ArrayList<int[]> list = new ArrayList<>();

        Arrays.sort(grid , (a , b) -> a[0] - b[0]);

        int start = grid[0][0];
        int end = grid[0][1];

        for(int i = 1 ; i < grid.length ; i++) {
            if(end >= grid[i][0]) {
                end = Math.max(end , grid[i][1]);
            } else {
                list.add(new int[]{start , end});

                start = grid[i][0];
                end = grid[i][1];
            }
        }

        list.add(new int[]{start , end});

        return list.toArray(new int[list.size()][]);
    }
}