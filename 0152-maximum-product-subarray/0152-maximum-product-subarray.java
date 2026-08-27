class Solution {
    public int maxProduct(int[] nums) {
        int maxEnding = nums[0];
        int minEnding = nums[0];
        int ans = nums[0];

        for(int i = 1 ; i < nums.length ; i++) {
            int way1 = maxEnding * nums[i];
            int way2 = minEnding * nums[i];
            int way3 = nums[i];

            maxEnding = Math.max(way1 , Math.max(way2 , way3));
            minEnding = Math.min(way1 , Math.min(way2 , way3));

            ans = Math.max(ans , Math.max(maxEnding , minEnding));
        }
        return ans;
    }
}