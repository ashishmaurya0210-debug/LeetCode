class Solution {
    public int findContentChildren(int[] greed, int[] cookies) {
        Arrays.sort(greed);
        Arrays.sort(cookies);

        int left = 0 ; 
        int right = 0;

        while(left < cookies.length && right < greed.length) {
            if(cookies[left] >= greed[right]) {
                right++;
            }
            left++;
        }

        return right;
    }
}