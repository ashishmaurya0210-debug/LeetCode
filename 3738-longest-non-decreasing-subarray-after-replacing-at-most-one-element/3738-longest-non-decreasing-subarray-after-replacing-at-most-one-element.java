
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int ans = 1;
        int prev = 0;

        int left = 0;
        int right = 0;

        while(left < n) {

            right = left;

            while(right + 1 < n && nums[right] <= nums[right + 1]) {
                right++;
            }

            int len = right - left + 1;

            ans = Math.max(ans, Math.min(n, len + 1));

            if((left >= 2 && nums[left - 2] <= nums[left]) ||
               (left >= 1 && left < n - 1 && nums[left - 1] <= nums[left + 1])) {

                ans = Math.max(ans, prev + len);
            }

            prev = len;
            left = right + 1;
        }

        return ans;
    }
}
