
class Solution {
    public int[] pivotArray(int[] nums, int pivot) {

        int pivotElement = 0;
        int lesserElement = 0;

        for(int i = 0 ; i < nums.length ; i++) {
            if(nums[i] == pivot) {
                pivotElement++;
            } else if(nums[i] < pivot) {
                lesserElement++;
            }
        }

        int[] ans = new int[nums.length];

        int lesserIndex = 0;
        int pivotIndex = lesserElement;
        int greaterIndex = pivotIndex + pivotElement;

        for(int i = 0 ; i < nums.length ; i++) {
            if(nums[i] < pivot) {
                ans[lesserIndex++] = nums[i];
            } else if(nums[i] > pivot) {
                ans[greaterIndex++] = nums[i];
            } else {
                ans[pivotIndex++] = nums[i];
            }
        }

        return ans;
    }
}
