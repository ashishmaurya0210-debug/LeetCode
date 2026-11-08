
class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int min = 1;
        int max = 0;

        for(int i = 0; i < piles.length; i++) {
            max = Math.max(max, piles[i]);
        }

        int minSpeed = max;

        while(min <= max) {
            int mid = min + (max - min) / 2;

            long hour = 0;

            for(int i = 0; i < piles.length; i++) {
                hour += (piles[i] - 1L) / mid + 1;
            }

            if(hour <= h) {
                minSpeed = mid;
                max = mid - 1;
            } else {
                min = mid + 1;
            }
        }

        return minSpeed;
    }
}
