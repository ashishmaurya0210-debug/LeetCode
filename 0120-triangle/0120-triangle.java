class Solution {
    private int minimumPath(List<List<Integer>> list , int i , int j , int[][] dp) {
        if(i == list.size()-1) {
            if(j < list.get(list.size()-1).size()) {
                return list.get(i).get(j);
            }
            return Integer.MAX_VALUE;
        }

        if(dp[i][j] != Integer.MAX_VALUE) {
            return dp[i][j];
        }

        int same = minimumPath(list , i+1 , j , dp);
        int more = minimumPath(list , i+1 , j+1 , dp);

        return dp[i][j] = list.get(i).get(j) + Math.min(same , more);
    }

    public int minimumTotal(List<List<Integer>> triangle) {
        int[][] dp = new int[triangle.size()][triangle.get(triangle.size()-1).size()];
        for(int i = 0 ; i < triangle.size() ; i++) {
            Arrays.fill(dp[i] , Integer.MAX_VALUE);
        }
        return minimumPath(triangle , 0 , 0 , dp);
    }
}