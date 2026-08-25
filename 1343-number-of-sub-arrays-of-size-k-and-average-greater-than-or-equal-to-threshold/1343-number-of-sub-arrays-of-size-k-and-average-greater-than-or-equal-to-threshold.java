class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int low = 0;

        double sum = 0;
        int count = 0;

        for(int i = 0 ; i < k ; i++) {
            sum = sum + arr[i];
        }

        double avg = sum / k;

        if(avg >= threshold) {
            count++;
        }

        for(int i = k ; i < arr.length ; i++) {
            sum = sum + arr[i] - arr[low++];

            avg = sum / k;

            if(avg >= threshold) {
                count++;
            }
        }
        return count;
    }
}