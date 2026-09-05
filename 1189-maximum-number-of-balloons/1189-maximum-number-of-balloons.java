class Solution {
    public int maxNumberOfBalloons(String text) {
        String s = "balloon";

        if(text.length() < s.length()) {
            return 0;
        }

        HashMap<Character , Integer> map = new HashMap<>();

        for(int i = 0 ; i < text.length() ; i++) {
            char ch = text.charAt(i);

            map.put(ch , map.getOrDefault(ch , 0) + 1);
        }

        int count = 0;
        boolean end = false;

        while(true) {
            for(int i = 0 ; i < s.length() ; i++) {
                char ch = s.charAt(i);

                if (!map.containsKey(ch) || map.get(ch) == 0) {
                    end = true;
                    break;
                }

                map.put(ch , map.get(ch) - 1);
            }

            if(end) {
                break;
            }

            count++;
        }
        return count;
    }
}