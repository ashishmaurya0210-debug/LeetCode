class Solution {
    public int hepler(int n , int pos , HashSet<Integer> set , HashMap<Set<Integer>, Integer> dp) {
        if(pos == n+1) {
            return 1;
        }

        if(dp.containsKey(set)) {
            return dp.get(set);
        }

        int count = 0;

        for(int i = 1 ; i <= n ; i++) {
            if(!set.contains(i) && (i % pos == 0 || pos % i == 0)) {
                set.add(i);
                count += hepler(n , pos + 1 , set , dp);
                set.remove(i);
            }
        }

        dp.put(new HashSet<>(set) , count);

        return count;
    }
    public int countArrangement(int n) {
        HashSet<Integer> set = new HashSet<>();

        HashMap<Set<Integer>, Integer> dp = new HashMap<>();

        return hepler(n , 1 , set , dp);
    }
}