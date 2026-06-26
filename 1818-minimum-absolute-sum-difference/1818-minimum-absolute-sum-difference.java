import java.util.*;

class Solution {
    public int minAbsoluteSumDiff(int[] nums1, int[] nums2) {
        int MOD = 1_000_000_007;
        int n = nums1.length;
        
        int[] sorted = nums1.clone();
        Arrays.sort(sorted);

        long totalSum = 0;
        int maxSaving = 0;

        for (int i = 0; i < n; i++) {
            int currentDiff = Math.abs(nums1[i] - nums2[i]);
            totalSum += currentDiff;

            int idx = Arrays.binarySearch(sorted, nums2[i]);

            if (idx < 0) {
                idx = -idx - 1;
            }

            int bestDiff = currentDiff;

            if (idx < n) {
                bestDiff = Math.min(bestDiff,
                        Math.abs(sorted[idx] - nums2[i]));
            }

            if (idx > 0) {
                bestDiff = Math.min(bestDiff,
                        Math.abs(sorted[idx - 1] - nums2[i]));
            }

            int saving = currentDiff - bestDiff;
            maxSaving = Math.max(maxSaving, saving);
        }

        return (int)((totalSum - maxSaving) % MOD);
    }
}

// class Solution {
//     public int minAbsoluteSumDiff(int[] nums1, int[] nums2) {
//         int maxAbsolute = 0;
//         int index = 0;
//         int absDiff = 0;

//         for(int i = 0 ; i < nums1.length ; i++) {
//             if(Math.abs(nums1[i] - nums2[i]) > maxAbsolute) {
//                 index = i;
//                 maxAbsolute = Math.abs(nums1[i] - nums2[i]);
//             }
//         }

//         int minDiff = Integer.MAX_VALUE;
//         int minIndex = 0;

//         for(int i = 0 ; i < index-1 ; i++) {
//             if(Math.abs(nums1[i] - nums2[i]) < minDiff) {
//                 minDiff = Math.abs(nums1[i] - nums2[i]);
//                 minIndex = i;
//             }
//         }

//         for(int int i = index+1 ; i < nums1.length ; i++) {
//             if(Math.abs(nums1[i] - nums2[i]) < minDiff) {
//                 minDiff = Math.abs(nums1[i] - nums2[i]);
//                 minIndex = i;
//             }
//         }

//         nums1[index] = nums1[minIndex];

//         for(int i = 0 ; i < nums1.length ; i++) {
//             absDiff = absDiff + Math.abs(nums1[i] - nums2[i]);
//         }

//         reutnr absDiff;
//     }
// }