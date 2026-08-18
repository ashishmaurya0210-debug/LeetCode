class Solution {
    public int removeDuplicates(int[] nums) {
        int left = 0;
        int count = 1;

        int num = 1;

        for(int right = 1 ; right < nums.length ; right++) {
            if(nums[right] == nums[right-1] && count >= 2) {
                continue;
            }

            if(nums[right] == nums[right-1] && count == 1) {
                count++;
                left++;
                nums[left] = nums[right];
                num++;
                continue;
            }

            if(nums[right] != nums[right-1]) {
                left++;
                nums[left] = nums[right];
                count = 1;
                num++;
            }
        }
        //give error in most of the cases , to handle the last element just add this --> nums[left] = nums[right];
        // if(count == 2) {
        //     nums[left] = nums[nums.length-1];
        // }

        return num;
    }
}