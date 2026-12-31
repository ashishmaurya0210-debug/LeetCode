class Solution {
    public int hepler(int n , int pos , HashSet<Integer> set) {
        if(pos == n+1) {
            return 1;
        }

        int count = 0;

        for(int i = 1 ; i <= n ; i++) {
            if(!set.contains(i) && (i % pos == 0 || pos % i == 0)) {
                set.add(i);
                count += hepler(n , pos + 1 , set);
                set.remove(i);
            }
        }

        return count;
    }
    public int countArrangement(int n) {
        HashSet<Integer> set = new HashSet<>();

        return hepler(n , 1 , set);
    }
}