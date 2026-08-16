class Solution {
    public int removeDuplicates(int[] nums) {
        if(nums.length == 1) {
            return 1;
        }
        
        int left = 0;
        int count = 1;
        for(int right = 1 ; right < nums.length ; right++) {
            if(nums[right] == nums[right-1]) {
                continue;
            } else {
                left++;
                nums[left] = nums[right];
                count++;
            }
        }
        return count;
    }
}