class Solution {
    public int jump(int[] nums) {
        int maxReach = 0;
        int copyMaxReach = 0;

        int count = 0;

        for (int i = 0; i < nums.length - 1; i++) {

            maxReach = Math.max(maxReach, i + nums[i]);
            //this means we have reached at the end of last jump range
            //Every time you reach the end of the current range (i == copyMaxReach), you need another jump to continue.
            if (i == copyMaxReach) {
                count++;
                copyMaxReach = maxReach;
            }
        }

        return count;
    }
}

//striver solution is better