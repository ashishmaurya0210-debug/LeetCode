class Solution {
    public int[] sortedSquares(int[] nums) {
        boolean increasing = false;

        if(nums[0] >= 0) {
            increasing = true;
        }
        
        if(increasing) {
            for(int i = 0 ; i < nums.length ; i++) {
                nums[i] = nums[i] * nums[i];
            }
            return nums;
        }

        boolean decreasing = false;

        if(nums[nums.length-1] <= 0) {
            decreasing = true;
        }

        if(decreasing) {
            for(int i = 0 ; i < nums.length ; i++) {
                nums[i] = nums[i] * nums[i];
            }

            int mid = nums.length / 2;

            for(int i = 0 ; i < mid ; i++) {
                int temp = nums[i];
                nums[i] = nums[nums.length-1-i];
                nums[nums.length-1-i] = temp;
            }

            return nums;
        }

        int pivot = -1;

        for(int i = 0 ; i < nums.length ; i++) {
            if(nums[i] >= 0) {
                pivot = i;
                break;
            }
        }

        int right = pivot;
        int left = pivot - 1;

        int[] ans = new int[nums.length];
        int index = 0;

        while(left >= 0 && right < nums.length) {

            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];

            if(leftSquare <= rightSquare) {
                ans[index] = leftSquare;
                left--;
            } else {
                ans[index] = rightSquare;
                right++;
            }

            index++;
        }

        while(left >= 0) {
            ans[index] = nums[left] * nums[left];
            left--;
            index++;
        }

        while(right < nums.length) {
            ans[index] = nums[right] * nums[right];
            right++;
            index++;
        }

        return ans;
    }
}