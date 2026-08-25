class Solution {
    public int longestSubarray(int[] nums) {
        int low = 0;
        int high = 0;
        
        int maxLen = 0;

        int zero = 0;

        while(high < nums.length) {
            int num = nums[high];


            if(num == 0) {
                zero++;
            }

            while(zero > 1) {
                if(nums[low] == 0) {
                    zero--;
                }
                low++;
            }

            maxLen = Math.max(maxLen , high - low);
            high++;
        }
        return maxLen;
    }
}