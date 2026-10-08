class Solution {
    private boolean helper(String s , int index , int count , Boolean[][] dp) {
        if(count < 0) {
            return false;
        }

        if(index == s.length()) {
            return count == 0;
        }

        if(dp[index][count] != null) {
            return dp[index][count];
        }

        char ch = s.charAt(index);

        if(ch == '(') {
            return helper(s , index + 1 , count + 1 , dp);
        }

        if(ch == ')') {
            return helper(s , index + 1 , count - 1 , dp);
        }

        return dp[index][count] = helper(s , index + 1 , count + 1 , dp) || helper(s , index + 1 , count - 1 , dp) || helper(s , index + 1 , count , dp);
    }
    public boolean checkValidString(String s) {
        Boolean[][] dp = new Boolean[s.length()][s.length()];
        for(int i = 0 ; i < s.length() ; i++) {
            Arrays.fill(dp[i] , null);
        }
        return helper(s , 0 , 0 , dp);
    }
}