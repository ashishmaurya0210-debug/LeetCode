class Solution {
    public int waysToSplitArray(int[] nums) {
        int n = nums.length;

        long[] pre = new long[n];
        long[] suff = new long[n];

        pre[0] = 0;
        suff[0] = 0;

        for(int i = 1; i < n; i++) {
            pre[i] = pre[i - 1] + nums[i - 1];
        }

        for(int i = n - 2; i >= 0; i--) {
            suff[i] = suff[i + 1] + nums[i + 1];
        }

        int split = 0;

        for(int i = 0; i < n - 1; i++) {
            if(pre[i + 1] >= suff[i]) {
                split++;
            }
        }

        return split;
    }
}