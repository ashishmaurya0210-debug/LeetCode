class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        int[] preAvg = new int[n];
        int[] suffAvg = new int[n];
        int[] avgDiff = new int[n];

        long pre = 0;
        for(int i = 0; i < n; i++) {
            pre += nums[i];

            preAvg[i] = (int)(pre / (i+1));
        }

        long suff = 0;
        for(int i = n-1; i >= 0; i--) {
            suff += nums[i];

            suffAvg[i] = (int)(suff / (n-i));
        }

        for(int i = 0; i < n; i++) {
            if(i+1 == n) {
                break;
            }

            int diff = Math.abs(preAvg[i] - suffAvg[i+1]);
            avgDiff[i] = diff;
        }
        avgDiff[n-1] = preAvg[n-1];

        int smallestDiff = avgDiff[0];
        int index = 0;

        for(int i = 1; i < n; i++) {
            if(smallestDiff > avgDiff[i]) {
                smallestDiff = avgDiff[i];
                index = i;
            }
        }

        return index;
    }
}
