class Solution {
    public int minOperations(int[] nums, int x) {
        int n = nums.length;

        int left = 0;
        int right = n - 1;
        int ans = n + 1;

        while (left < n && nums[left] <= x) {
            x -= nums[left++];
        }

        if (x == 0) {
            ans = left;
        }

        while (right >= left) {
            x -= nums[right--];

            while (x < 0 && left > 0) {
                x += nums[--left];
            }

            if (x < 0) {
                break;
            }

            if (x == 0) {
                int steps = left + (n - 1 - right);
                ans = Math.min(ans, steps);
            }
        }

        return ans == n + 1 ? -1 : ans;
    }
}