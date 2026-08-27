// class Solution {
//     public int maxSubArray(int[] nums) {
//         int left = 0;
//         int right = 0;
//         int currSum = 0;
//         int maxSum = nums[0];

        
//         while(right < nums.length) {
//             currSum = currSum + nums[right];

//             while(currSum < maxSum && left < right) {
//                 currSum = currSum - nums[left];
//                 left++;
//             }
//             maxSum = Math.max(maxSum , currSum);
//             right++;
//         }
//         return maxSum;
//     }
// }
class Solution {
    public int maxSubArray(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;
        
        for (int i = 0; i < nums.length; i++) {
            currSum = currSum + nums[i];
            maxSum = Math.max(maxSum , currSum);
            if(currSum < 0) {
                currSum = 0;
            }
        }
        return maxSum;
    }
}
