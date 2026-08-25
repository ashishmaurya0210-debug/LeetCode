class Solution {
    public boolean fun(int[] have, int[] need) {
        for (int i = 0; i < 256; i++) {
            if (have[i] < need[i]) {
                return false;
            }
        }
        return true;
    }

    public String minWindow(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n < m) {
            return "";
        }

        int[] have = new int[256];
        int[] need = new int[256];

        for (int i = 0; i < m; i++) {
            need[t.charAt(i)]++;
        }

        int low = 0;
        int high = 0;

        int minLen = Integer.MAX_VALUE;
        int start = -1;

        while (high < n) {

            have[s.charAt(high)]++;

            while (fun(have, need)) {

                int len = high - low + 1;

                if (len < minLen) {
                    minLen = len;
                    start = low;
                }

                have[s.charAt(low)]--;
                low++;
            }

            high++;
        }

        if (start == -1) {
            return "";
        }

        return s.substring(start, start + minLen);
    }
}