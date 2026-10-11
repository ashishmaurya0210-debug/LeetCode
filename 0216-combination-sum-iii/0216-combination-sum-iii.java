class Solution {
    private void helper(int[] nums , int index , int target , int k , List<List<Integer>> Oami , List<Integer> list) {
        if(index == nums.length) {
            if(target == 0 && k == 0) {
                Oami.add(new ArrayList<>(list));
            }
            return;
        }

        if(target == 0 && k == 0) {
            Oami.add(new ArrayList<>(list));
            return;
        }

        if(target < 0 || k < 0) {
            return;
        }

        //pick
        list.add(nums[index]);
        helper(nums , index + 1 , target - nums[index] , k - 1 , Oami , list);
        list.remove(list.size() - 1);

        //not pick
        helper(nums , index + 1 , target , k , Oami , list);
    }
    
    public List<List<Integer>> combinationSum3(int k, int target) {
        int[] nums = { 1 , 2 , 3 , 4 , 5 , 6 , 7 , 8 , 9};

        List<List<Integer>> Oami = new ArrayList<>();
        List<Integer> list = new ArrayList<>();

        helper(nums , 0 , target , k , Oami , list);

        return Oami;
    }
}