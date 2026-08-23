class Solution {
    private int maxKFruits(int[] fruits , int k) {
        HashMap<Integer , Integer> map = new HashMap<>();

        int low = 0;
        int high = 0;

        int maxLen = 1;

        while(high < fruits.length) {
            int num = fruits[high];

            map.put(num , map.getOrDefault(num , 0) + 1);

            while(map.size() > k) {
                int currFruit = fruits[low];

                map.put(currFruit , map.get(currFruit) - 1);

                if(map.get(currFruit) == 0) {
                    map.remove(currFruit);
                }

                low++;
            }
            //question want <= k elements
            if(map.size() <= k) {
                maxLen = Math.max(maxLen , high - low + 1);
            }

            high++;
        } 

        return maxLen;
    }
    public int totalFruit(int[] fruits) {
        return maxKFruits(fruits , 2);
    }
}