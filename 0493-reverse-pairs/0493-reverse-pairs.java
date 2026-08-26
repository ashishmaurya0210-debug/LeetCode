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

        for(int i = low ; i <= high ; i++) {
            nums[i] = temp[i - low];
        }
    }

    private int countPairs(int[] nums , int low , int mid , int high) {
        int count = 0;
        
        int right = mid+1;

        for(int i = low ; i <= mid ; i++) {
            while(right <= high && (long)nums[i] > 2L * nums[right]) {
                right++;
            }

            count += (right - (mid+1));
        }

        return count;
    }
    private int mergeSort(int[] nums , int low , int high) {
        int count = 0;

        if(low >= high) {
            return count;
        }

        int mid = low + (high - low)/2;

        count += mergeSort(nums , low , mid);
        count += mergeSort(nums , mid+1 , high);
        
        count += countPairs(nums , low , mid , high);

        merge(nums , low , mid , high);

        return count;
    }
    public int reversePairs(int[] nums) {
        return mergeSort(nums , 0 , nums.length-1);
    }
}