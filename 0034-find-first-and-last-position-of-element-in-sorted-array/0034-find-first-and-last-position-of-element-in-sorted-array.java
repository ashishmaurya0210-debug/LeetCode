class Solution {
    public int[] searchRange(int[] nums, int target) {

        int[] ans = {-1, -1};

        if(nums.length == 0) {
            return ans;
        }

        int left = 0;
        int right = nums.length - 1;

        // first 
        while(left < right) {

            int mid = left + (right - left) / 2;

            if(nums[mid] >= target) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        if(nums[left] != target) {
            return ans;
        }

        ans[0] = left;

        // last 
        left = 0;
        right = nums.length - 1;

        while(left < right) {

            int mid = left + (right - left + 1) / 2;

            if(nums[mid] <= target) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }

        ans[1] = right;

        return ans;
    }
}