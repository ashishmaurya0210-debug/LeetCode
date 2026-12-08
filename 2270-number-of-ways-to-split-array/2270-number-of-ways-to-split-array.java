class Solution {
    public int waysToSplitArray(int[] nums) {
        int n = nums.length;

        long[] preAvg = new long[n];
        long[] suffAvg = new long[n];

        long pre = 0;

        for(int i = 0; i < n; i++) {
            pre += nums[i];
            preAvg[i] = pre;
        }

        long suff = 0;

        for(int i = n-1; i >= 0; i--) {
            suff += nums[i];
            suffAvg[i] = suff;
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