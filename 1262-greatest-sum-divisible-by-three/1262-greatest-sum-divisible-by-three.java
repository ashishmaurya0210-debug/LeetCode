class Solution {
    private int helper(int[] nums , int i , int remainder , int[][] dp) {
        if(i < 0) {
            if(remainder == 0) {
                return 0;
            }

            return Integer.MIN_VALUE;
        }

        if(dp[i][remainder] != -1) {
            return dp[i][remainder];
        }

        int notPicked = helper(nums , i-1 , remainder , dp);

        int picked = Integer.MIN_VALUE;

        int previousRemainder = (remainder - nums[i] % 3 + 3) % 3;

        int value = helper(nums , i-1 , previousRemainder , dp);

        if(value != Integer.MIN_VALUE) {
            picked = nums[i] + value;
        }

        return dp[i][remainder] = Math.max(picked , notPicked);
    }

    public int maxSumDivThree(int[] nums) {

        int[][] dp = new int[nums.length][3];

        for(int i = 0 ; i < nums.length ; i++) {
            Arrays.fill(dp[i] , -1);
        }

        return helper(nums , nums.length-1 , 0 , dp);
    }
}