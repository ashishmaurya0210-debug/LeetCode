class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int low = 0;

        double sum = 0;
        double avg = 0;

        for(int i = 0 ; i < k ; i++) {
            sum = sum + nums[i];
        }

        avg = sum / k;

        for(int i = k ; i < nums.length ; i++) {
            sum = sum + nums[i] - nums[low];
            low++;

            avg = Math.max(avg , sum / k);
        }
        return avg;
    }
}