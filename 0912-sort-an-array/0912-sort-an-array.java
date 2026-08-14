class Solution {
    private void merge(int[] nums , int low , int mid , int high) {
        int[] temp = new int[high - low + 1];

        int left = low;
        int right = mid+1;
        int k = 0;

        while(left <= mid && right <= high) {
            if(nums[left] <= nums[right]) {
                temp[k] = nums[left];
                left++;
            } else {
                temp[k] = nums[right];
                right++;
            }
            k++;
        }

        while(left <= mid) {
            temp[k] = nums[left];
            left++;
            k++;
        }

        while(right <= high) {
            temp[k] = nums[right];
            right++;
            k++;
        }

        for(int i = 0 ; i < temp.length ; i++) {
            nums[low + i] = temp[i];
        }
    }
    private void mergeSort(int[] nums , int low , int high) {
        if(low >= high) {
            return;
        }

        int mid = low + (high - low) / 2;

        mergeSort(nums , low , mid);
        mergeSort(nums , mid+1 , high);
        merge(nums , low , mid , high);
    }
    public int[] sortArray(int[] nums) {
        mergeSort(nums , 0 , nums.length-1);
        return nums;
    }
}