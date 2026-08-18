class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> Oami = new ArrayList<>();

        Arrays.sort(nums);

        for(int i = 0 ; i < nums.length-2 ; i++) {
            if(i > 0 && nums[i] == nums[i-1]) {
                continue;
            }

            int num = nums[i];

            int left = i+1;
            int right = nums.length-1;

            while(left < right) {
                int sum = nums[left] + nums[right];

                if(num == -sum) {
                    List<Integer> list = new ArrayList<>();

                    list.add(num);
                    list.add(nums[left]);
                    list.add(nums[right]);
                    Oami.add(list);

                    left++;
                    right--;

                    while(left < right && nums[right] == nums[right+1]) {
                        right--;
                    }

                    while(left < right && nums[left] == nums[left-1]) {
                        left++;
                    }
                } else if(sum < -num) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return Oami;
    }
}