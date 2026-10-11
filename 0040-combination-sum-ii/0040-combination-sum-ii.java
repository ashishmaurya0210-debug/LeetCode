class Solution {
    private void helper(int[] nums , int index , int target , List<List<Integer>> Oami , List<Integer> list) {
        if(index == nums.length) {
            if(target == 0) {
                Oami.add(new ArrayList<>(list));
            }
            return;
        }

        if(target == 0) {
            Oami.add(new ArrayList<>(list));
            return;
        }

        if(target < 0) {
            return;
        }

        // while(index < nums.length && index > 0 && nums[index - 1] == nums[index]) {
        //     index++;
        // }

        //pick
        list.add(nums[index]);
        helper(nums , index + 1 , target - nums[index] , Oami , list);
        list.remove(list.size() - 1);


        while(index < nums.length-1 && nums[index+1] == nums[index]) {
            index++;
        }

        //notPick
        helper(nums , index + 1 , target , Oami , list);

    }
    public List<List<Integer>> combinationSum2(int[] nums , int target) {
        Arrays.sort(nums);
        List<List<Integer>> Oami = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        helper(nums , 0 , target , Oami , list);
        return Oami;

    }
}