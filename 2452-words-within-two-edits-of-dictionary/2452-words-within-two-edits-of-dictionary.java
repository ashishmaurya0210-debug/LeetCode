class Solution {
    public List<String> twoEditWords(String[] queries, String[] dictionary) {

        List<String> list = new ArrayList<>();

        for(String word : queries) {
            for(String dictWord : dictionary) {
            int change = 0;

                for(int i = 0 ; i < dictWord.length() ; i++) {
                    if(word.charAt(i) != dictWord.charAt(i)) {
                        change++;
                    }
                    if(change > 2) {
                        break;
                    }
                }

                if(change <= 2) {
                    list.add(word);
                    break;
                }
            }
        }
        return list;
    }
}