class Solution {
    private int maxKFruits(int[] fruits, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int low = 0;
        int high = 0;

        int len = 0;

        while(high < fruits.length) {
            int fruit = fruits[high];

            map.put(fruit, map.getOrDefault(fruit, 0) + 1);

            while(map.size() > k) {
                int currFruit = fruits[low];

                map.put(currFruit, map.get(currFruit) - 1);

                if(map.get(currFruit) == 0) {
                    map.remove(currFruit);
                }

                low++;
            }

            len = Math.max(len, high - low + 1);

            high++;
        }

        return len;
    }

    public int totalFruit(int[] fruits) {
        return maxKFruits(fruits, 2);
    }
}