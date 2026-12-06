class Solution {
    private int bfs(HashMap<String , List<String>> adj , String start , String end) {
        Queue<String> q = new LinkedList<>();
        HashSet<String> visited = new HashSet<>();

        q.offer(start);
        visited.add(start);

        int level = 1;

        while(!q.isEmpty()) {
            int size = q.size();

            for(int i = 0 ; i < size ; i++) {
                String word = q.poll();

                if(word.equals(end)) {
                    return level;
                }

                for(String next : adj.get(word)) {
                    if(!visited.contains(next)) {
                        visited.add(next);
                        q.offer(next);
                    }
                }
            }
            level++;
        }
        return 0;
    }

    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

        if(!wordList.contains(endWord)) {
            return 0;
        }

        HashMap<String , List<String>> adj = new HashMap<>();

        List<String> words = new ArrayList<>(wordList);

        if(!words.contains(beginWord)) {
            words.add(beginWord);
        }

        for(String word : words) {
            adj.put(word , new ArrayList<>());
        }

        for(int i = 0 ; i < words.size()-1 ; i++) {
            for(int j = i+1 ; j < words.size() ; j++) {
                String str1 = words.get(i);
                String str2 = words.get(j);

                int change = 0;

                for(int k = 0 ; k < str1.length() ; k++) {
                    if(str1.charAt(k) != str2.charAt(k)) {
                        change++;
                    }
                }

                if(change == 1) {
                    adj.get(str1).add(str2);
                    adj.get(str2).add(str1);
                }
            }
        }

        return bfs(adj , beginWord , endWord);
    }
}