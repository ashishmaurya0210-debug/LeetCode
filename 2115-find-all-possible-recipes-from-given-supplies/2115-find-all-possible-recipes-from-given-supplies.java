class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        int n = recipes.length;
        Set<String> st = new HashSet<>(Arrays.asList(supplies));
        
        // adj
        Map<String, List<Integer>> adj = new HashMap<>(); // ingredient ---> recipe
        int[] indegree = new int[n];
        
        for (int recipe = 0; recipe < n; recipe++) {
            for (String ingredient : ingredients.get(recipe)) {
                if (!st.contains(ingredient)) {
                    adj.putIfAbsent(ingredient, new ArrayList<>());
                    adj.get(ingredient).add(recipe);
                    indegree[recipe]++;
                }
            }
        }
        
        Queue<Integer> q = new LinkedList<>();
        
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }
        
        List<String> cooked = new ArrayList<>();

        while (!q.isEmpty()) {
            int i = q.poll();
            String recipe = recipes[i];
            cooked.add(recipe);
            
            if (adj.containsKey(recipe)) {
                for (int idx : adj.get(recipe)) {
                    indegree[idx]--;
                    if (indegree[idx] == 0) {
                        q.add(idx);
                    }
                }
            }
        }
        
        return cooked;
    }
}