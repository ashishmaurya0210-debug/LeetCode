class Solution {
    public int longestConsecutive(int[] nums) {
        // Arrays.sort(nums);

        // int left = nums[0];
        // int right = nums[1];
        // int diff = right - left;

        // int maxLen = 0;

        // if(right - left == diff && right < nums.length && left < right) {
        //     left++;
        //     right++;
        //     maxLen++;
        // }
        // return maxLen;



        Set<Integer> set = new HashSet<>();

        for(int num : nums) {
            set.add(num);
        }

        int maxLen = 0;

        for(int num : set) {
            if(!set.contains(num-1)) {
                int currNum = num;
                int currLen = 1;

                while(set.contains(currNum+1)) {
                    currNum++;
                    currLen++;
                }
                maxLen = Math.max(maxLen , currLen);
            }
        }
        return maxLen;
    }
}