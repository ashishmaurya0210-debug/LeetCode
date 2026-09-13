class Solution {
    public int[] searchRange(int[] nums, int target) {
        if(nums.length == 0) {
            return new int[]{-1, -1};
        }

        int[] ans = new int[]{-1, -1};

        int left = 0;
        int right = nums.length - 1;

        // left
        while(left <= right) {
            int mid = left + (right - left) / 2;

            if(nums[mid] == target) {
                ans[0] = mid;
                right = mid - 1;
            } 
            else if(nums[mid] < target) {
                left = mid + 1;
            } 
            else {
                right = mid - 1;
            }
        }

        left = 0;
        right = nums.length - 1;

        // right
        while(left <= right) {
            int mid = left + (right - left) / 2;

            if(nums[mid] == target) {
                ans[1] = mid;
                left = mid + 1;
            } 
            else if(nums[mid] > target) {
                right = mid - 1;
            } 
            else {
                left = mid + 1;
            }
        }

        return ans;
    }
}

// class Solution {
//     public int[] searchRange(int[] nums, int target) {
//         if(nums.length == 0) {
//             return new int[]{-1 , -1};
//         }

//         int[] ans = new int[2];

//         int left = 0;
//         int right = nums.length-1;

//         //left
//         while(left <= right) {
//             int mid = left + (right - left) / 2;

//             if(nums[mid] == target) {
//                 right = mid;

//                 if(left == right) {
//                     ans[0] = left;
//                     break;
//                 }
//             } else if(nums[mid] < target) {
//                 left = mid + 1;
//             } else {
//                 right = mid - 1;
//             }
//         }

//         left = 0;
//         right = nums.length-1;

//         while(left <= right) {
//             int mid = left + (right - left) / 2;

//             if(nums[mid] == target) {
//                 left = mid;

//                 if(left == right) {
//                     ans[1] = right;
//                     break;
//                 }
//             } else if(nums[mid] > target) {
//                 right = mid - 1;
//             } else {
//                 left = mid + 1;
//             }
//         }

//         if(left != right) {
//             return new int[]{-1 , -1};
//         }

//         return ans;

//     }
// }