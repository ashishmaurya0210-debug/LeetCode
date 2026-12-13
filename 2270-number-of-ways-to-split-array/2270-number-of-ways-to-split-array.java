class Solution {
    public int waysToSplitArray(int[] nums) {
        int n = nums.length;

        long[] preAvg = new long[n];
        long[] suffAvg = new long[n];

        long preSum = 0;

        for(int i = 0; i < n; i++) {
            preSum += nums[i];
            preAvg[i] = preSum;
        }

        long suffSum = 0;

        for(int i = n-1; i >= 0; i--) {
            suffSum += nums[i];
            suffAvg[i] = suffSum;
        }

        int split = 0;

        for(int i = 0; i < n-1; i++) {
            if(preAvg[i] >= suffAvg[i+1]) {
                split++;
            }
        }

        return split;
    }
}