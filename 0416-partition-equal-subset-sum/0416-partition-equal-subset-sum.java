class Solution {
    private boolean helper(int[] nums , int sum , int i , Boolean[][] dp) {
        if(i < 0) {
            if(sum == 0) {
                return true;
            }
            return false;
        }

        if(sum < 0) {
            return false;
        }

        if(dp[i][sum] != null) {
            return dp[i][sum];
        }

        boolean picked = helper(nums , sum - nums[i] , i-1 , dp);
        boolean notPicked = helper(nums , sum , i-1 , dp);

        return dp[i][sum] = picked || notPicked;
    }
    public boolean canPartition(int[] nums) {
        int totalSum = 0;

        for(int i = 0 ; i < nums.length ; i++) {
            totalSum += nums[i];
        }

        if(totalSum % 2 != 0) {
            return false;
        }

        int sum = totalSum / 2;

        Boolean[][] dp = new Boolean[nums.length][sum+1];
        for(int i = 0 ; i < nums.length ; i++) {
            Arrays.fill(dp[i] , null);
        }

        return helper(nums , sum , nums.length-1 , dp);


    }
}