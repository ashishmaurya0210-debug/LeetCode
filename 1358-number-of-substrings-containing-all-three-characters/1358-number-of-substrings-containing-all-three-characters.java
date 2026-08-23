class Solution {
    public int numberOfSubstrings(String s) {
        HashMap<Character ,Integer> map = new HashMap<>();

        int low = 0;
        int high = 0;

        int count = 0;

        while(high < s.length()) {
            char ch = s.charAt(high);

            map.put(ch , map.getOrDefault(ch , 0) + 1);

            while(map.size() == 3) {
                count = count + s.length() - high;

                map.put(s.charAt(low) , map.get(s.charAt(low)) - 1);

                if(map.get(s.charAt(low)) == 0) {
                    map.remove(s.charAt(low));
                }

                low++;
            }
            high++;
        }
        return count;
    }
}