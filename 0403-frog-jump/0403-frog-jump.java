class Solution {

    Boolean[][] dp;

    private boolean jump(HashMap<Integer , Integer> map , int[] stones , int i , int lastJump , Boolean[][] dp) {
        if(i == stones.length-1) {
            return true;
        }

        if(dp[i][lastJump] != null) {
            return dp[i][lastJump];
        }

        boolean less = false;
        if(lastJump > 1 && map.containsKey(stones[i] + lastJump - 1)) {
            less = jump(map , stones , map.get(stones[i] + lastJump - 1) , lastJump - 1 , dp);
        }

        boolean equal = false;
        if(lastJump > 0 && map.containsKey(stones[i] + lastJump)) {
            equal = jump(map , stones , map.get(stones[i] + lastJump) , lastJump , dp);
        }

        boolean more = false;
        if(map.containsKey(stones[i] + lastJump + 1)) {
            more = jump(map , stones , map.get(stones[i] + lastJump + 1) , lastJump + 1 , dp);
        }

        return dp[i][lastJump] = less || equal || more;
    }

    public boolean canCross(int[] stones) {
        HashMap<Integer , Integer> map = new HashMap<>();

        dp = new Boolean[stones.length][stones.length+1];

        for(int i = 0 ; i < stones.length ; i++) {
            map.put(stones[i] , i);
        }

        return jump(map , stones , 0 , 0 , dp);
    }
}