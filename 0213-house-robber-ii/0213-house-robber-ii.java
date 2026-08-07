class Solution {
    public int helper(int[] nums , int index , int[] dp) {
        if(index == 0) {
            return nums[index];
        } 

        if(index < 0) {
            return 0;
        }

        if(dp[index] != -1) {
            return dp[index];
        }

        int picked = nums[index] + helper(nums , index-2 , dp);
        int notPicked = helper(nums , index-1 , dp);

        return dp[index] = Math.max(picked , notPicked);
    }
    public int rob(int[] nums) {

        if(nums.length == 1) {
            return nums[0];
        }

        int[] dp1 = new int[nums.length-1];
        Arrays.fill(dp1 , -1);
        int ans = helper(nums , nums.length-2 , dp1);

        int[] copy = new int[nums.length-1];    
        for(int i = 1 ; i < nums.length ; i++) {
            copy[i-1] = nums[i];
        }
        int[] dp2 = new int[nums.length-1];
        Arrays.fill(dp2 , -1);
        int ans2 = helper(copy , copy.length-1 , dp2);

        return Math.max(ans , ans2);
    }
}

// class Solution {
//     public int helper(int[] nums , int index , int[] dp , boolean[] visited) {
//         if(index == 0) {
//             if(!visited[nums.length-1]) {
//                 return nums[index];
//             }
//             return 0;
//         } 

//         if(index < 0) {
//             return 0;
//         }

//         if(dp[index] != -1) {
//             return dp[index];
//         }

//         visited[index] = true;
//         int picked = nums[index] + helper(nums , index-2 , dp , visited);
//         visited[index] = false;

//         int notPicked = helper(nums , index-1 , dp , visited);

//         return dp[index] = Math.max(picked , notPicked);
//     }
//     public int rob(int[] nums) {

//         boolean[] visited = new boolean[nums.length];
//         int[] dp = new int[nums.length];
//         Arrays.fill(dp , -1);
//         return helper(nums , nums.length-1 , dp , visited);
//     }
// }

// // class Solution {
// //     private int houseRobber(int[] nums , int i , int[] dp , boolean[] visited) {
// //         int n = nums.length;
// //         int index = i % n;

// //         if(index == 0) {
// //             return nums[index];
// //         }

// //         if(index < 0) {
// //             return 0;
// //         }

// //         if(dp[index] != -1) {
// //             return dp[index];
// //         }

// //         boolean[]
// //         int picked = nums[index] + houseRobber(nums , i - 2 , dp);
// //         int notPicked = houseRobber(nums , i - 1 , dp);

// //         return dp[index] = Math.max(picked , notPicked);
// //     }

// //     public int rob(int[] nums) {
// //         int n = nums.length;

// //         boolean[] visited = new boolean[n];

// //         int[] dp = new int[n+1];
// //         Arrays.fill(dp , -1);
// //         return houseRobber(nums , 2 * n - 1 , dp , visited);

// //     }
// // }