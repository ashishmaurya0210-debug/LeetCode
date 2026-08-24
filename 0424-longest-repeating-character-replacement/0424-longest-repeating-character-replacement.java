class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];

        int[] hash = new int[26];

        int low = 0;
        int high = 0;

        int maxFreq = 0;
        int maxLen = 0;

        while(high < s.length()) {
            char ch = s.charAt(high);

            hash[ch - 'A']++;

            maxFreq = Math.max(maxFreq , hash[ch - 'A']);

            while((high - low + 1) - maxFreq > k) {
                char currChar = s.charAt(low);

                hash[currChar - 'A']--;
                low++;
            }

            maxLen = Math.max(maxLen , high - low + 1);
            high++;
        }
        return maxLen;
    }
}