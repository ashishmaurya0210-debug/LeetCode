
class Solution {
    public int[][] merge(int[][] nums) {
        if(nums.length == 0) {
            return new int[0][0];
        }

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        Arrays.sort(nums , (a , b) -> a[0] - b[0]);

        int start = nums[0][0];
        int end = nums[0][1];

        for(int i = 1 ; i < nums.length ; i++) {
            if(end >= nums[i][0]) {
                end = Math.max(end , nums[i][1]);
                continue;
            } else {
                list.add(new ArrayList<>(Arrays.asList(start , end)));
                start = nums[i][0];
                end = nums[i][1];
            }
        }

        list.add(new ArrayList<>(Arrays.asList(start , end)));

        int[][] ans = new int[list.size()][2];

        for(int i = 0 ; i < list.size() ; i++) {
            ans[i][0] = list.get(i).get(0);
            ans[i][1] = list.get(i).get(1);
        }

        return ans;
    }
}
