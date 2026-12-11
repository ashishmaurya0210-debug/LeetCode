class Solution {
    public int[] plusOne(int[] digits) {

        int carry = 1;

        for(int i = digits.length - 1 ; i >= 0 ; i--) {

            int num = digits[i] + carry;

            digits[i] = num % 10;
            carry = num / 10;

            if(carry == 0) {
                return digits;
            }
        }

        ArrayList<Integer> Oami = new ArrayList<>();

        Oami.add(1);

        for(int i = 0 ; i < digits.length ; i++) {
            Oami.add(digits[i]);
        }

        int[] nums = new int[Oami.size()];

        for(int i = 0 ; i < Oami.size() ; i++) {
            nums[i] = Oami.get(i);
        }

        return nums;
    }
}

// class Solution {
//     public int[] plusOne(int[] digits) {
//         int num = digits[digits.length-1] + 1;
//         int dupNum = num;
        
//         ArrayList<Integer> Oami = new ArrayList<>();

//         for(int i = 0 ; i < digits.length-1 ; i++) {
//             Oami.add(digits[i]);
//         }

//         if(num/10 != 0) {
//             Oami.add(num/10);
//             num = dupNum;
//             Oami.add(num%10);
//         } else {
//             Oami.add(num%10);
//         }

//         int[] nums = new int[Oami.size()];
//         for(int i = 0 ; i < Oami.size() ; i++) {
//             nums[i] = Oami.get(i);
//         }

//         return nums;
//     }
// }