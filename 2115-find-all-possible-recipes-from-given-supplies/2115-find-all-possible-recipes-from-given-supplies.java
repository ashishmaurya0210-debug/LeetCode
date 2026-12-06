
class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        int n = recipes.length;
        List<String> result = new ArrayList<>();

        HashSet<String> set = new HashSet<>();

        for(String supply : supplies) {
            set.add(supply);
        }

        boolean[] cooked = new boolean[n];

        int count = n;

        while(count-- > 0) {
            for(int j = 0; j < n; j++) {
                if(cooked[j]) {
                    continue;
                }

                boolean banpaega = true;

                for(int k = 0; k < ingredients.get(j).size(); k++) {
                    if(!set.contains(ingredients.get(j).get(k))) {
                        banpaega = false;
                        break;
                    }
                }

                if(banpaega) {
                    set.add(recipes[j]);
                    result.add(recipes[j]);
                    cooked[j] = true;
                }
            }
        }

        return result;
    }
}
