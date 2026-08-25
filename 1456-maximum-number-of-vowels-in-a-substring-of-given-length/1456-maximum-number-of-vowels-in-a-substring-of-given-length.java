class Solution {
    public int maxVowels(String s, int k) {
        int low = 0;
        
        int count = 0;
        for(int i = 0 ; i < k ; i++) {
            char ch = s.charAt(i);

            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }

        int max = count;

        int high = k;

        while(high < s.length()) {
            char ch = s.charAt(high);

            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }

            int leftChar = s.charAt(low);
            if(leftChar == 'a' || leftChar == 'e' || leftChar == 'i' || leftChar == 'o' || leftChar == 'u') {
                count--;
            }
            low++;
            high++;

            max = Math.max(max , count);
        }
        return max;
    }
}