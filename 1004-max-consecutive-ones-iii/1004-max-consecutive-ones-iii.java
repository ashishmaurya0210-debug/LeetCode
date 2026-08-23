class Solution {
    public int longestOnes(int[] nums, int k) {
        int low = 0;
        int high = 0;

        int maxLen = 0;

        int zero = 0;

        while(high < nums.length) {

            if(nums[high] == 0) {
                zero++;
            }

            if(zero > k) {
                if(nums[low] == 0) {
                    zero--;
                }
                low++;
            }

            if(zero <= k) {
                maxLen = Math.max(maxLen , high - low + 1);
            }
            
            high++;
        }
        return maxLen;
    }
}