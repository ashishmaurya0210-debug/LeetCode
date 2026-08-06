class Solution {
    private int sum(int[] nums , int target , int i , int ans) {
        if(i == nums.length) {
            if(ans == target) {
                return 1;
            }
            return 0;
        }

        int plus = sum(nums , target , i+1 , ans + nums[i]);
        int minus = sum(nums , target , i+1 , ans - nums[i]);

        return plus + minus;
    }
    public int findTargetSumWays(int[] nums, int target) {
        return sum(nums , target , 0 , 0);
    }
}