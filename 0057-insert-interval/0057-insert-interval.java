
class Solution {
    public int[][] insert(int[][] nums, int[] newInterval) {
        ArrayList<int[]> list = new ArrayList<>();

        boolean found = false;

        int start = newInterval[0];
        int end = newInterval[1];

        for(int i = 0 ; i < nums.length ; i++) {
            if(!found) {
                if(nums[i][1] < start) {
                    list.add(new int[]{nums[i][0], nums[i][1]});
                }
                else if(nums[i][0] <= end) {
                    start = Math.min(start , nums[i][0]);
                    end = Math.max(end , nums[i][1]);
                }
                else {
                    list.add(new int[]{start , end});
                    found = true;
                    list.add(new int[]{nums[i][0], nums[i][1]});
                }
            }
            else {
                list.add(new int[]{nums[i][0], nums[i][1]});
            }
        }

        if(!found) {
            list.add(new int[]{start , end});
        }

        return list.toArray(new int[list.size()][]);
    }
}
