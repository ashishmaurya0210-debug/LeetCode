class Solution {
    private int helper(int[] nums , int sum , int ans , int i , HashMap<String , Integer> dp) {
        if(i < 0) {
            if(ans == sum) {
                return 1;
            }
            return 0;
        }

        String key = i + "," + ans;

        if(dp.containsKey(key)) {
            return dp.get(key);
        }

        int plus = helper(nums , sum , ans + nums[i] , i-1 , dp);
        int minus = helper(nums , sum , ans - nums[i] , i-1 , dp);

        dp.put(key , plus + minus);

        return plus + minus;
    }

    public int findTargetSumWays(int[] nums, int target) {
        HashMap<String , Integer> dp = new HashMap<>();

        return helper(nums , target , 0 , nums.length-1 , dp);
    }
}

// class Solution {
//     private int helper(int[] nums , int sum , int ans , int i , int[][] dp) {
//         if(i < 0) {
//             if(ans == sum) {
//                 return 1;
//             }
//             return 0;
//         }

//         if(ans > sum) {
//             return 0;
//         }

//         if(dp[i][ans] != -1) {
//             return dp[i][ans];
//         }

//         int plus = helper(nums , sum , ans + nums[i] , i-1 , dp);
//         int minus = helper(nums , sum , ans - nums[i] , i-1 , dp);

//         return dp[i][ans] = plus + minus;


//     }
//     public int findTargetSumWays(int[] nums, int target) {
//         int[][] dp = new int[nums.length+1][target+1];
//         for(int i = 0 ; i < nums.length ; i++) {
//             Arrays.fill(dp[i] , -1);
//         }

//         return helper(nums , target , 0 , nums.length , dp);
//     }
// }