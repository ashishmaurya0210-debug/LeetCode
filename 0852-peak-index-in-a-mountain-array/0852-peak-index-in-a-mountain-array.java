class Solution {
    public int peakIndexInMountainArray(int[] nums) {
        if(nums.length == 0) {
            return 0;
        }

        for(int k = 0 ; k < nums.length - 1 ; k++) {
            if(nums[k] > nums[k+1]) {
                return k;
            }
        }

        return 0;
    }
}