class Solution {
    public int findJudge(int n, int[][] trust) {
        int[] outDegree = new int[n+1];
        int[] inDegree = new int[n+1];

        for(int i = 0 ; i < trust.length ; i++) {
            int people = trust[i][0];
            int trusted = trust[i][1];

            outDegree[people]++;
            inDegree[trusted]++;
        }

        int judge = -1;

        for(int i = 1 ; i <= n ; i++) {
            if(outDegree[i] == 0 && inDegree[i] == n-1) {
                judge = i;
                break;
            }
        }

        return judge;
    }
}