class Solution {
    public int maximumSum(int[] nums) {
        int noDelete = nums[0];
        int oneDelete = Integer.MIN_VALUE/2;
        int ans = nums[0];

        for(int i = 1 ; i < nums.length ; i++) {
            int prevNoDel = noDelete;

            noDelete = Math.max(nums[i] , noDelete + nums[i]);
            oneDelete = Math.max(prevNoDel , oneDelete + nums[i]);

            ans = Math.max(ans , Math.max(noDelete , oneDelete));
        }
        return ans;




        // int maxEnding = nums[0];
        // int minEl = nums[0];
        // int ans = nums[0];

        // int min = nums[0];
        // for(int i = 1 ; i < nums.length ; i++) {
        //     if(min > nums[i]) {
        //         min = nums[i];
        //     }
        // }

        // for(int i = 0 ; i < nums.length ; i++) {
        //     minEl = Math.min(minEl , nums[i]);
        //     int way1 = maxEnding + nums[i];
        //     int way2 = nums[i];

        //     maxEnding = Math.max(way1 , way2);
        //     ans = Math.max(ans , maxEnding);
        // }

        // if(ans == min) {
        //     return ans;
        // }
        
        // return ans + Math.abs(minEl);
    }
}