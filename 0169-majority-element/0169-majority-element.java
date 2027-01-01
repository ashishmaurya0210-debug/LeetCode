class Solution {
    public int majorityElement(int[] nums) {
        int num = -1;
        int count = 0;

        for(int i = 0 ; i < nums.length ; i++) {
            if(num == -1) {
                num = nums[i];
                count++;
                continue;
            }

            if(num == nums[i]) {
                count++;
            } else {
                count--;

                if(count == 0) {
                    num = nums[i];
                    count = 1;
                }
            }
        }

        return num;
    }
}