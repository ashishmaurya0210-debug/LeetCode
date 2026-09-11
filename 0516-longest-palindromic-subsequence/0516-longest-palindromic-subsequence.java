class Solution {

    private boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        for(int i = 0 ; i < s.length() / 2 ; i++) {
            if(s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    private int longestPalindrome(String s , int left , int right , int[][] dp) {

        if(left > right) {
            return 0;
        }

        if(left == right) {
            return 1;
        }

        if(dp[left][right] != -1) {
            return dp[left][right];
        }

        char ch1 = s.charAt(left);
        char ch2 = s.charAt(right);

        int pick = 0;
        int notPick = 0;

        if(ch1 == ch2) {
            pick = 2 + longestPalindrome(s , left + 1 , right - 1 , dp);
        }

        else {
            int leftPick = longestPalindrome(s , left + 1 , right , dp);

            int rightPick = longestPalindrome(s , left , right - 1 , dp);

            notPick = Math.max(leftPick , rightPick);
        }

        return dp[left][right] = Math.max(pick , notPick);
    }

    public int longestPalindromeSubseq(String s) {

        int[][] dp = new int[s.length()][s.length()];

        for(int i = 0 ; i < s.length() ; i++) {
            Arrays.fill(dp[i] , -1);
        }

        return longestPalindrome(s , 0 , s.length() - 1 , dp);
    }
}
