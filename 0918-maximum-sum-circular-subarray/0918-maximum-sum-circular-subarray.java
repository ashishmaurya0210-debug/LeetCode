class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int maxEnding = nums[0];
        int maxAns = nums[0];

        int minEnding = nums[0];
        int minAns = nums[0];

        int sum = nums[0];

        for(int i = 1 ; i < nums.length ; i++) {

            sum += nums[i];

            maxEnding = Math.max(maxEnding + nums[i] , nums[i]);
            minEnding = Math.min(minEnding + nums[i] , nums[i]);

            maxAns = Math.max(maxAns , maxEnding);
            minAns = Math.min(minAns , minEnding);
        }

        if(maxAns < 0) {
            return maxAns;
        }

        return Math.max(maxAns , sum - minAns);
    }
}