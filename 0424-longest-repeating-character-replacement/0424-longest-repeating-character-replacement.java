class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0;
        int right = 0;

        int maxLen = 0;
        int maxFreq = 0;

        int[] hash = new int[26];

        while(right < s.length()) {
            char ch = s.charAt(right);

            hash[ch - 'A']++;

            maxFreq = Math.max(maxFreq , hash[ch - 'A']);

            while((right - left + 1) - maxFreq > k) {
                char leftChar = s.charAt(left);
                hash[leftChar - 'A']--;

                maxFreq = 0;

                for(int i = 0 ; i < 26 ; i++) {
                    maxFreq = Math.max(maxFreq , hash[i]);
                }
                left++;
            }

            if((right - left + 1) - maxFreq <= k) {
                maxLen = Math.max(maxLen , (right - left + 1));
            }

            right++;
        }
        return maxLen;
    }
}