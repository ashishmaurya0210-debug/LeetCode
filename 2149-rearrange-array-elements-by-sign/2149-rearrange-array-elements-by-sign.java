class Solution {
    public int[] rearrangeArray(int[] nums) {
        int pos = 0;
        int neg = 1;

        int[] ans = new int[nums.length];

        for(int i = 0 ; i < nums.length ; i++) {
            int num = nums[i];
            if(num > 0) {
                ans[pos] = num;
                pos = pos + 2;
            }

            if(num < 0) {
                ans[neg] = num;
                neg = neg + 2;
            }
        }

        return ans;
    }
}