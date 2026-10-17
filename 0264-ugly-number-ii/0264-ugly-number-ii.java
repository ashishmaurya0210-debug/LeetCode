class Solution {
    public int nthUglyNumber(int n) {
        int[] arr = new int[n + 1];

        arr[1] = 1;

        int i2 = 1;
        int i3 = 1;
        int i5 = 1;

        for (int i = 2; i <= n; i++) {
            int i2UglyNum = arr[i2] * 2;
            int i3UglyNum = arr[i3] * 3;
            int i5UglyNum = arr[i5] * 5;

            int minUglyNum = Math.min(i2UglyNum, Math.min(i3UglyNum, i5UglyNum));

            arr[i] = minUglyNum;

            if (minUglyNum == i2UglyNum) {
                i2++;
            }

            if (minUglyNum == i3UglyNum) {
                i3++;
            }

            if (minUglyNum == i5UglyNum) {
                i5++;
            }
        }

        return arr[n];
    }
}