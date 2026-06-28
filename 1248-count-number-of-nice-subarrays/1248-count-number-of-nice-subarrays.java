class Solution {
    public int numberOfSubarrays(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        int preSum = 0;
        int ans = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] % 2 != 0) {
                preSum++;
            }

            if (map.containsKey(preSum - k)) {
                ans += map.get(preSum - k);
            }

            if (map.containsKey(preSum)) {
                map.put(preSum, map.get(preSum) + 1);
            } else {
                map.put(preSum, 1);
            }
        }

        return ans;
    }
}