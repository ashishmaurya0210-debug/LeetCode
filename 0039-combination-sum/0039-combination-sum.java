class Solution {
    public void helper(int[] nums , int index , int target , List<List<Integer>> Oami , List<Integer> list) {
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

        //pick
        list.add(nums[index]);
        helper(nums , index , target - nums[index] , Oami , list);
        list.remove(list.size() - 1);

        //not pick
        helper(nums , index + 1 , target , Oami , list);
    }

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> Oami = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        helper(nums , 0 , target , Oami , list);
        return Oami;
    }
}