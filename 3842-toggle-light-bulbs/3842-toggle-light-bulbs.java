class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] freq = new int[101];

        for(int i = 0 ; i < bulbs.size() ; i++) {
            int bulb = bulbs.get(i);

            freq[bulb]++;
        }

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 1 ; i <= 100 ; i++) {
            int size = freq[i];

            if(size % 2 != 0) {
                list.add(i);
            }
        }

        return list;
    }
}