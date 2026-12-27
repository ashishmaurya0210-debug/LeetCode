class Solution {
    public int minOperations(int[] nums, int x) {
        int n = nums.length;

        int left = 0;
        int right = n - 1;

        int ans = Integer.MAX_VALUE;

        while (left < n && x >= nums[left]) {
            x -= nums[left];
            left++;
        }

        if (x == 0) {
            ans = left;
        }

        while (right >= 0) {
            x -= nums[right];
            right--;

            while (left > 0 && (x < 0 || left > right + 1)) {
                left--;
                x += nums[left];
            }

            if (x < 0) {
                break;
            }

            if (x == 0) {
                int operations = left + (n - right - 1);

                ans = Math.min(ans, operations);
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}