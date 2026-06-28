
class Solution {
    public boolean canPlaceFlowers(int[] bed, int n) {

        if (n == 0) {
            return true;
        }

        for (int i = 0; i < bed.length; i++) {

            if (bed[i] == 0 &&
                (i == 0 || bed[i - 1] == 0) &&
                (i == bed.length - 1 || bed[i + 1] == 0)) {

                bed[i] = 1;
                n--;

                if (n == 0) {
                    return true;
                }
            }
        }

        return false;
    }
}

// class Solution {
//     public boolean canPlaceFlowers(int[] bed, int n) {

//         if(bed[0] == 0) {
//             n--;
//         }

//         for(int i = 1 ; i < bed.length ; i++) {
//             if(bed[i-1] == 0 && bed[i] == 0) {
//                 continue;
//             }

//             if(bed[i] == 0) {
//                 n--;
//             }

//             if(n== 0) {
//                 return true;
//             }
//         }
//         return false;
//     }
// }