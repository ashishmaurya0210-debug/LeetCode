class Solution {
    public int maxProduct(String[] words) {
        int n = words.length;
        int[] mask = new int[n];

        for(int i = 0 ; i < n ; i++) {
            String s = words[i];

            for(int j = 0 ; j < s.length() ; j++) {
                char ch = s.charAt(j);

                mask[i] = mask[i] | (1 << (ch - 'a'));
            }
        }

        int max = 0;

        for(int i = 0 ; i < n-1 ; i++) {
            for(int j = i+1 ; j < n ; j++) {
                if((mask[i] & mask[j]) == 0) {
                    max = Math.max(max , words[i].length() * words[j].length());
                }
            }
        }
        return max;
    }
}

//brute force

// class Solution {
//     public int maxProduct(String[] words) {
//         int n = words.length;

//         int max = 0;

//         for(int i = 0 ; i < n-1 ; i++) {
//             String s = words[i];

//             HashMap<Character , Integer> map = new HashMap<>();

//             for(int j = 0 ; j < s.length() ; j++) {
//                 char ch = s.charAt(j);
//                 map.put(ch , j);
//             }

//             for(int k = i+1 ; k < words.length ; k++) {
//                 String str = words[k];

//                 boolean common = false;

//                 for(int l = 0 ; l < str.length() ; l++) {
//                     char ch = str.charAt(l);

//                     if(map.containsKey(ch)) {
//                         common = true;
//                         break;
//                     }
//                 }

//                 if(!common) {
//                     max = Math.max(max , s.length() * str.length());
//                 }
//             }
//         }
//         return max;
//     }
// }