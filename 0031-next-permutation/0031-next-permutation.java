
class Solution {
    public void nextPermutation(int[] nums) {
        int index = -1;

        for(int i = nums.length - 2; i >= 0; i--) {
            if(nums[i] < nums[i+1]) {
                index = i;
                break;
            }
        }

        if(index == -1) {
            reverse(nums, 0, nums.length - 1);
            return;
        }

        for(int i = nums.length - 1; i > index; i--) {
            if(nums[i] > nums[index]) {
                int temp = nums[i];
                nums[i] = nums[index];
                nums[index] = temp;
                break;
            }
        }

        reverse(nums, index + 1, nums.length - 1);
    }

    public void reverse(int[] nums, int left, int right) {
        while(left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
    }
}


// class Solution {
//     public void nextPermutation(int[] nums) {
//         boolean nextPermutation = false;
//         for(int i = nums.length - 2 ; i >= 0 ; i--) {
//             if(nums[i] >= nums[i+1]) {
//                 continue;
//             } else {
//                 int temp = nums[i];
//                 nums[i] = nums[i+1];
//                 nums[i+1] = temp;
//                 nextPermutation = true;
//                 break;
//             }
//         }

//         if(!nextPermutation) {
//             for(int i = 0 ; i < nums.length/2 ; i++) {
//                 int temp = nums[nums.length-1-i];
//                 nums[nums.length-1-i] = nums[i];
//                 nums[i] = temp;
//             }
//         }
//     }
// }