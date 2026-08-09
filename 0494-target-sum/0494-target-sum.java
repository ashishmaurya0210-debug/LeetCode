class Solution {
    private int helper(int[] nums , int sum , int ans , int index) {
        if(index < 0) {
            if(ans == sum) {
                return 1;
            }
            return 0;
        }

        int plus = helper(nums , sum , ans + nums[index] , index-1);
        int minus = helper(nums , sum , ans - nums[index] , index-1);

        return plus + minus;
    }

    public int findTargetSumWays(int[] nums, int target) {
        return helper(nums , target , 0 , nums.length-1);
    }
}