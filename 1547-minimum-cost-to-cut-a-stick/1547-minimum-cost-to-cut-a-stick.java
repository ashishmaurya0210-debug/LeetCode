class Solution {
    private int cut(int[] cuts , int left , int right , int[][] dp) {
        if(left > right) {
            return 0;
        }

        if(dp[left][right] != -1) {
            return dp[left][right];
        }

        int min = Integer.MAX_VALUE;
        for(int i = left ; i <= right ; i++) {
            int cost = cuts[right+1] - cuts[left-1] + cut(cuts , left , i-1 , dp) + cut(cuts , i+1 , right , dp);
            min = Math.min(min , cost);
        }
        return dp[left][right] = min;
    }
    public int minCost(int n, int[] cuts) {
        int[] nums = new int[cuts.length+2];

        nums[0] = 0;
        nums[nums.length-1] = n;

        for(int i = 0 ; i < cuts.length ; i++) {
            nums[i+1] = cuts[i];
        }

        Arrays.sort(nums);

        int[][] dp = new int[nums.length+1][nums.length+1];
        for(int i = 0 ; i < nums.length ; i++) {
            Arrays.fill(dp[i] , -1);
        }
        return cut(nums , 1 , nums.length-2 , dp);
    }
}