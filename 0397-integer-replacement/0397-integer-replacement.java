class Solution { 
    private int replacement(long n, int ways, HashMap<Long, Integer> dp) { 
        if(n == 1) { 
            return ways; 
        } 
        
        if(dp.containsKey(n)) { 
            return ways + dp.get(n); 
        } 
        
        int currentWays = ways; 
        
        if(n % 2 == 0) { 
            ways++; int ans = replacement(n / 2, ways, dp); 
            dp.put(n, ans - currentWays); 
            return ans; 
        } 
        
        ways++; 
        
        int ans = Math.min( replacement(n - 1, ways, dp), replacement(n + 1, ways, dp) ); 
        dp.put(n, ans - currentWays); 
        return ans; 
    } 
    
    public int integerReplacement(int n) { 
        HashMap<Long, Integer> dp = new HashMap<>(); 
        return replacement(n, 0, dp);   
    } 
}


// class Solution {
//     private int replacement(int n , int ways , int[][] dp) {
//         if(n == 1) {
//             return ways;
//         }

//         if(dp[n][ways] != -1) {
//             return dp[n][ways];
//         }

//         if(n % 2 == 0) {
//             ways++;
//             return dp[n][ways] = replacement(n/2 , ways , dp);
//         }

//         ways++;

//         return dp[n][ways] = Math.min(replacement(n-1 , ways , dp) , replacement(n+1 , ways , dp));
//     }
//     public int integerReplacement(int n) {
//         int[][] dp = new int[n+1][n+1];
//         for(int i = 0 ; i < n ; i++) {
//             Arrays.fill(dp[i] , -1);
//         }

//         return replacement(n , 0 , dp);
//     }
// }