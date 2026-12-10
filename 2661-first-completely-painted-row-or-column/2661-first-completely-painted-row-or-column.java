class Solution {

    public int firstCompleteIndex(int[] arr, int[][] mat) {

        int m = mat.length;
        int n = mat[0].length;

        HashMap<Integer, Integer> mp = new HashMap<>();

        // Store value -> index in arr
        for(int i = 0; i < arr.length; i++) {
            mp.put(arr[i], i);
        }

        int minIndex = Integer.MAX_VALUE;

        // Check every row
        for(int row = 0; row < m; row++) {

            int lastIndex = Integer.MIN_VALUE;

            for(int col = 0; col < n; col++) {

                int val = mat[row][col];

                int idx = mp.get(val);

                lastIndex = Math.max(lastIndex, idx);
            }

            minIndex = Math.min(minIndex, lastIndex);
        }

        // Check every column
        for(int col = 0; col < n; col++) {

            int lastIndex = Integer.MIN_VALUE;

            for(int row = 0; row < m; row++) {

                int val = mat[row][col];

                int idx = mp.get(val);

                lastIndex = Math.max(lastIndex, idx);
            }

            minIndex = Math.min(minIndex, lastIndex);
        }

        return minIndex;
    }
}