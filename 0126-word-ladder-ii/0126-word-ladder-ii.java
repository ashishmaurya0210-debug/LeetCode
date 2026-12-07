class Solution {

    public void dfs(String word, String beginWord,
                    HashMap<String, List<String>> parents,
                    List<String> path,
                    List<List<String>> ans) {

        if(word.equals(beginWord)) {
            List<String> temp = new ArrayList<>(path);
            Collections.reverse(temp);
            ans.add(temp);
            return;
        }

        if(!parents.containsKey(word)) {
            return;
        }

        for(String prevWord : parents.get(word)) {
            path.add(prevWord);

            dfs(prevWord, beginWord, parents, path, ans);

            path.remove(path.size() - 1);
        }
    }

    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {

        List<List<String>> ans = new ArrayList<>();

        HashSet<String> set = new HashSet<>(wordList);

        if(!set.contains(endWord)) {
            return ans;
        }

        Queue<String> q = new LinkedList<>();
        q.offer(beginWord);

        set.remove(beginWord);

        HashMap<String, List<String>> parents = new HashMap<>();

        boolean found = false;

        while(!q.isEmpty() && !found) {

            int size = q.size();

            HashSet<String> usedOnLevel = new HashSet<>();

            for(int j = 0; j < size; j++) {

                String word = q.poll();

                for(int i = 0; i < word.length(); i++) {

                    for(char ch = 'a'; ch <= 'z'; ch++) {

                        char replacedCharArray[] = word.toCharArray();
                        replacedCharArray[i] = ch;

                        String replacedWord = new String(replacedCharArray);

                        if(set.contains(replacedWord)) {

                            parents.putIfAbsent(replacedWord, new ArrayList<>());
                            parents.get(replacedWord).add(word);

                            if(usedOnLevel.add(replacedWord)) {
                                q.offer(replacedWord);
                            }

                            if(replacedWord.equals(endWord)) {
                                found = true;
                            }
                        }
                    }
                }
            }

            for(String it : usedOnLevel) {
                set.remove(it);
            }
        }

        if(found) {
            List<String> path = new ArrayList<>();
            path.add(endWord);

            dfs(endWord, beginWord, parents, path, ans);
        }

        return ans;
    }
}