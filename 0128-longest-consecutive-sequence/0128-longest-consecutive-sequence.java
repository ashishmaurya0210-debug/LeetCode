class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();

        int maxLen = 0;

        for(int number : nums) {
            set.add(number);
        }

        for(int num : set) {
            if(!set.contains(num-1)) {
                int currLen = 1;
                while(set.contains(num+1)) {
                    currLen++;
                    // set.remove(num);
                    num = num+1;
                }

                maxLen = Math.max(maxLen , currLen);
            }
        }
        return maxLen;
    }
}