class Solution {
    public int longestContinuousSubstring(String s) {

        int maxLen = 1;
        int currLen = 1;

        for(int i = 1 ; i < s.length() ; i++) {
            if((char)(s.charAt(i) - 1) == s.charAt(i-1)) {
                currLen++;
            } else {
                currLen = 1;
            }
            maxLen = Math.max(currLen , maxLen);
        }

        // i was thinking to do same as 128(longest something)
        // HashSet<Character> set = new HashSet<>();

        // for (int i = 0; i < s.length(); i++) {
        //     set.add(s.charAt(i));
        // }

        // int maxLen = 0;

        // for(char ch : s.toCharArray()) {
        //     if(!set.contains((char)(ch - 1))) {
                
        //         char currChar = ch;
        //         int currLen = 1;

        //         while(set.contains((char)(currChar + 1))) {
        //             currChar++;
        //             currLen++;
        //         }

        //         maxLen = Math.max(maxLen , currLen);
        //     }
        // }

        return maxLen;
    }
}