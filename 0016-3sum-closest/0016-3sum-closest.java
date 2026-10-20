class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);

        int closestSum = Integer.MAX_VALUE;
        int diffValue = Integer.MAX_VALUE;

        for(int i = 0 ; i < nums.length - 2 ; i++) {
            if(i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = nums.length - 1;

            // target = target - nums[i];

            while(left < right) {
                int sum = nums[left] + nums[right] + nums[i];

                // closestSum = Math.min(closestSum , Math.abs(target - sum));
                int diff = Math.abs(target - sum);

                if(diff < diffValue) {
                    diffValue = diff;
                    closestSum = sum;
                }
                
                if(sum == target) {
                    return sum;
                } else if(sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return closestSum;
    }
}