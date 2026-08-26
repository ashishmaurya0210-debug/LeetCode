class Solution {

    private int atMost(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int low = 0;
        int high = 0;

        int count = 0;

        while(high < nums.length) {

            int num = nums[high];

            map.put(num, map.getOrDefault(num, 0) + 1);

            while(map.size() > k) {

                int number = nums[low];

                map.put(number, map.get(number) - 1);

                if(map.get(number) == 0) {
                    map.remove(number);
                }

                low++;
            }

            count = count + (high - low + 1);

            high++;
        }

        return count;
    }

    public int subarraysWithKDistinct(int[] nums, int k) {

        return atMost(nums, k) - atMost(nums, k - 1);
    }
}
//TC --> O(n2)

// class Solution {
//     public int subarraysWithKDistinct(int[] nums, int k) {
//         HashMap<Integer , Integer> map = new HashMap<>();

//         int low = 0;
//         int high = 0;

//         int count = 0;

//         while(high < nums.length) {
//             int num = nums[high];

//             map.put(num , map.getOrDefault(num , 0) + 1);

//             if(map.size() > k) {
//                 // int number = nums[low];

//                 // map.put(number , map.get(number) - 1);

//                 // if(map.get(number) == 0) {
//                 //     map.remove(number);
//                 // }

//                 // map.remove(num);
//                 map.clear();

//                 low++;
//                 high = low;
//                 continue;
//             }

//             if(map.size() == k) {
//                 count++;
//             }

//             high++;
//         }
//         return count;
//     }
// }