class Solution {
    public int[] arrayChange(int[] nums, int[][] operate) {
        int[] num = new int[nums.length];

        HashMap<Integer , Integer> map = new HashMap<>();

        for(int i = 0 ; i < nums.length ; i++) {
            map.put(nums[i] , i);
            num[i] = nums[i];
        }

        for(int i = 0 ; i < operate.length ; i++) {
            if(map.containsKey(operate[i][0])) {
                int index = map.get(operate[i][0]);

                map.remove(operate[i][0]);
                map.put(operate[i][1], index);

                num[index] = operate[i][1];
            }
        }

        return num;
    }
}