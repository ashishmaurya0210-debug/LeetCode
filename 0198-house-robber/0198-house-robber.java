class Solution {
    private int houseRobber(int[] nums , int index , int[] dp) {
        if(index == 0) {
            return nums[index];
        }

        if(index < 0) {
            return 0;
        }
        
        if(dp[index] != -1) {
            return dp[index];
        }

        int picked = nums[index] + houseRobber(nums , index - 2 , dp);
        int notPicked = houseRobber(nums , index-1 , dp);

        return dp[index] = Math.max(picked , notPicked);
    }
    public int rob(int[] nums) {
        int[] dp = new int[nums.length + 1];
        Arrays.fill(dp , -1);
        return houseRobber(nums , nums.length-1 , dp);
    }
}