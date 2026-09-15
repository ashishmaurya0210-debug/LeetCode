class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while(left <= right) {
            int mid = left + (right - left) / 2;

            if(nums[mid] == target) {
                return mid;
            }

            if(nums[left] <= nums[mid]) {
                if(nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if(nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }
}


// class Solution {
//     public int search(int[] nums, int target) {
//         boolean part1 = false;
//         boolean part2 = false;

//         int n = nums.length;

//         if(target <= nums[n-1]) {
//             part2 = true;
//         } else if(target > nums[n-1] ){
//             part1 = true;
//         }

//         int left = 0;
//         int right = n-1;

//         if(part1) {
//             while(left <= right) {
//                 int mid = left + (right - left) / 2;

//                 if(nums[mid] >= target && target >= nums[left]) {
//                     right = mid;

//                     if(left == right) {
//                         return left;
//                     }
//                 } else {
//                     left = mid + 1;
//                 }
//             }
//         }

//         if(part2) {
//             while(left <= right) {
//                 int mid = left + (right - left) / 2;

//                 if(nums[mid] >= target && nums[mid] <= nums[right]) {
//                     right = mid;

//                     if(left == right) {
//                         return left;
//                     }
//                 } else if(nums[mid] >= target && nums[mid] > nums[right]) {
//                     left = mid + 1;
//                 }
//             }
//         }
//         return -1;
//     }
// }