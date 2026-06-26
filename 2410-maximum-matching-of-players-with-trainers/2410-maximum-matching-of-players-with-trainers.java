class Solution {
    public int matchPlayersAndTrainers(int[] players, int[] trainers) {
        Arrays.sort(players);
        Arrays.sort(trainers);

        int left = 0;
        int right = 0;

        while(left < trainers.length && right < players.length) {
            if(trainers[left] >= players[right]) {
                right++;
            }
            left++;
        }
        return right;
    }
}