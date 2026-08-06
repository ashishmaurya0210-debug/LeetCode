class Solution {
    private boolean jump(HashMap<Integer , Integer> map , int[] stones , int i , int lastJump , Boolean[][] dp) {
        if(i == stones.length - 1) {
            return true;
        }

        if(dp[i][lastJump] != null) {
            return dp[i][lastJump];
        }

        boolean less = false;
        if(lastJump - 1 > 0 && map.containsKey(stones[i] + lastJump - 1)) {
            less = jump(
                map,
                stones,
                map.get(stones[i] + lastJump - 1),
                lastJump - 1,
                dp
            );
        }

        boolean equal = false;
        if(lastJump > 0 && map.containsKey(stones[i] + lastJump)) {
            equal = jump(
                map,
                stones,
                map.get(stones[i] + lastJump),
                lastJump,
                dp
            );
        }

        boolean more = false;
        if(map.containsKey(stones[i] + lastJump + 1)) {
            more = jump(
                map,
                stones,
                map.get(stones[i] + lastJump + 1),
                lastJump + 1,
                dp
            );
        }

        return dp[i][lastJump] = less || equal || more;
    }

    public boolean canCross(int[] stones) {
        HashMap<Integer , Integer> map = new HashMap<>();

        for(int i = 0 ; i < stones.length ; i++) {
            map.put(stones[i] , i);
        }

        Boolean[][] dp = new Boolean[stones.length][stones.length + 1];

        return jump(map , stones , 0 , 0 , dp);
    }
}


// class Solution {
//     private boolean jump(HashMap<Integer , Integer> map , int[] stones , int i , int lastJump) {
//         if(i == stones.length - 1) {
//             return true;
//         }

//         boolean less = false;
//         if(lastJump - 1 > 0 && map.containsKey(stones[i] + lastJump - 1)) {
//             less = jump(
//                 map,
//                 stones,
//                 map.get(stones[i] + lastJump - 1),
//                 lastJump - 1
//             );
//         }

//         boolean equal = false;
//         if(lastJump > 0 && map.containsKey(stones[i] + lastJump)) {
//             equal = jump(
//                 map,
//                 stones,
//                 map.get(stones[i] + lastJump),
//                 lastJump
//             );
//         }

//         boolean more = false;
//         if(map.containsKey(stones[i] + lastJump + 1)) {
//             more = jump(
//                 map,
//                 stones,
//                 map.get(stones[i] + lastJump + 1),
//                 lastJump + 1
//             );
//         }

//         return less || equal || more;
//     }

//     public boolean canCross(int[] stones) {
//         HashMap<Integer , Integer> map = new HashMap<>();

//         for(int i = 0 ; i < stones.length ; i++) {
//             map.put(stones[i] , i);
//         }

//         return jump(map , stones , 0 , 0);
//     }
// }

// // class Solution {
// //     private boolean jump(HashMap<Integer , Integer> map , int[] stones , int i , int lastJump) {
// //         if(i == stones.length-1) {
// //             return true;
// //         }

// //         int less = 0;
// //         if(map.contains(stones[i] + lastJump-1 )) {
// //             less = jump(map , stones , map.get(stones[i] + lastJump - 1) , map.get(stones[i] + lastJump - 1) - i);
// //         }

// //         int equal = 0;
// //         if(map.contains(stones[i] + lastJump )) {
// //             equal = jump(map , stones , map.get(stones[i] + lastJump) , map.get(stones[i] + lastJump) - i);
// //         }

// //         int more = 0;
// //         if(map.contains(stones[i] + lastJump+1)) {
// //             more = jump(map , stones , map.get(stones[i] + lastJump + 1) , map.get(stones[i] + lastJump + 1) - i);
// //         }

// //         return less + equal + more == stones.length-1

// //     }
// //     public boolean canCross(int[] stones) {
// //         HashMap<Integer , Integer> map = new HashMap<>();

// //         for(int i = 0 ; i < stones.length , i++) {
// //             map.put(stones , i);
// //         }

// //         return jump(map , stones , 0 , 1);
// //     }
// // }