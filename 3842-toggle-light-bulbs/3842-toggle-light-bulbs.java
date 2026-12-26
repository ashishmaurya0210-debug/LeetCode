class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0 ; i <= 100 ; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i = 0 ; i < bulbs.size() ; i++) {
            int bulb = bulbs.get(i);

            adj.get(bulb).add(bulb);
        }

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 1 ; i <= 100 ; i++) {
            int size = adj.get(i).size();

            if(size % 2 != 0) {
                list.add(i);
            }
        }

        return list;
    }
}