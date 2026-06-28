class Solution {
    public boolean canJump(int[] nums) {

        int left = 0;
        int right = 0;

        while (right < nums.length - 1) {

            int farthest = right;

            for (int i = left; i <= right; i++) {
                farthest = Math.max(farthest, i + nums[i]);
            }

            if (farthest == right) {
                return false; 
            }

            left = right + 1;
            right = farthest;
        }

        return true;
    }
}