class Solution {
    private boolean helper(int[] nums , int i , int sum , Boolean[][] dp) {
        if(sum == 0) {
            return true;
        }

        if(i < 0 || sum < 0) {
            return false;
        }

        if(dp[i][sum] != null) {
            return dp[i][sum];
        }

        boolean pick = helper(nums , i-1 , sum - nums[i] , dp);
        boolean notPick = helper(nums , i-1 , sum , dp);

        return dp[i][sum] = pick || notPick;
    }

    public boolean canPartition(int[] nums) {
        int sum = 0;
        for(int i = 0 ; i < nums.length ; i++) {
            sum += nums[i];
        }

        if(sum % 2 != 0) {
            return false;
        }

        Boolean[][] dp = new Boolean[nums.length][sum/2+1];
        for(int i = 0 ; i < nums.length ; i++) {
            Arrays.fill(dp[i] , null);
        }
        return helper(nums , nums.length-1 , sum/2 , dp);
    }
}