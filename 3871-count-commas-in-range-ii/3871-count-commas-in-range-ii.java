class Solution {
    public long countCommas(long n) {

        if(n <= 999) {
            return 0;
        }

        if(n <= 999999) {
            return n - 999;
        }

        if(n <= 999999999) {
            return 999000 + 2 * (n - 999999);
        }

        if(n <= 999999999999L) {
            return 1998999000L + 3 * (n - 999999999);
        }

        if(n <= 999999999999999L) {
            return 2998998999000L + 4 * (n - 999999999999L);
        }

        return 3998998998999005L;
    }
}