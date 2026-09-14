class Solution {
    public int peakIndexInMountainArray(int[] nums) {
        if(nums.length == 0) {
            return 0;
        }

        int left = 0;
        int right = nums.length - 1;

        while(left <= right) {
            int mid = left + (right - left) / 2;

            if(mid < nums.length - 1) {
                if(nums[mid] >= nums[mid+1]) {
                    right = mid;

                    if(left == right) {
                        // return left;
                        break;
                    }
                } else {
                    left = mid + 1;
                }
            }
        }
        return left;
    }
}