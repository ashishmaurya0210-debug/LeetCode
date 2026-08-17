class Solution {
    public int[] sortedSquares(int[] nums) {
        boolean positive = false;
        if(nums[0] >= 0) {
            positive = true;
        }

        int[] ans = new int[nums.length];
        for(int i = 0 ; i < nums.length ; i++) {
            ans[i] = nums[i] * nums[i];
        }

        if(positive) {
            return ans;
        }
        
        Arrays.sort(ans);
        return ans;
    }
}