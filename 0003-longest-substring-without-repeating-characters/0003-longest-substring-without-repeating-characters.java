class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length() == 0) {
            return 0;
        }

        HashSet<Character> set = new HashSet<>();

        int low = 0;
        int high = 0;

        int len = 1;

        while(high < s.length()) {
            char ch = s.charAt(high);

            while(set.contains(ch)) {
                set.remove(s.charAt(low));
                low++;
            }

            set.add(ch);

            len = Math.max(len, high - low + 1);

            high++;
        }

        return len;
    }
}