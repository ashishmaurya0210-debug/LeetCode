class Solution {
    public int findPeakElement(int[] nums) {
        if(nums.length == 1 || nums[0] > nums[1]) {
            return 0;
        } else if(nums.length > 1) {
            if(nums[nums.length - 1] > nums[nums.length - 2]) {
                return nums.length - 1;
            }
        }

        int left = 0;
        int right = nums.length - 1;

        while(left <= right) {
            int mid = left + (right - left) / 2;

            if(mid < nums.length - 1) {
                if(nums[mid] > nums[mid+1]) {
                    right = mid;

                    if(left == right) {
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