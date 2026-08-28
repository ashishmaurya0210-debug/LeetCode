class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int maxEnding = nums[0];
        int maxAns = nums[0];

        for(int i = 1 ; i < nums.length ; i++) {
            int way1 = maxEnding + nums[i];
            int way2 = nums[i];

            maxEnding = Math.max(way1 , way2);

            maxAns = Math.max(maxAns , maxEnding);
        }

        int minEnding = nums[0];
        int minAns = nums[0];

        for(int i = 1 ; i < nums.length ; i++) {
            int way1 = minEnding + nums[i];
            int way2 = nums[i];

            minEnding = Math.min(way1 , way2);

            minAns = Math.min(minAns , minEnding);
        }

        maxAns = Math.abs(maxAns);
        minAns = Math.abs(minAns);

        return Math.max(maxAns ,minAns);
    }
}