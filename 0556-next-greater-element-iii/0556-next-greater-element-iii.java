class Solution {
    public int nextGreaterElement(int n) {

        int original = n;

        int len = 0;
        int temp = n;

        while (temp > 0) {
            temp = temp / 10;
            len++;
        }

        int[][] info = new int[len][2];

        Stack<Integer> s = new Stack<>();

        temp = original;
        int index = 0;

        while (index < len) {

            int digit = temp % 10;

            while (!s.isEmpty() && s.peek() <= digit) {
                s.pop();
            }

            info[index][0] = digit;

            if (s.isEmpty()) {
                info[index][1] = -1;
            } else {
                info[index][1] = s.peek();
            }

            s.push(digit);

            temp = temp / 10;
            index++;
        }

        int pivot = -1;

        for (int i = 0; i < len; i++) {

            if (info[i][1] != -1) {
                pivot = i;
                break;
            }
        }

        if (pivot == -1) {
            return -1;
        }

        int pivotDigit = info[pivot][0];

        int greater = 10;
        int greaterIndex = -1;

        for (int i = 0; i < pivot; i++) {

            if (info[i][0] > pivotDigit &&
                info[i][0] < greater) {

                greater = info[i][0];
                greaterIndex = i;
            }
        }

        int tempDigit = info[pivot][0];

        info[pivot][0] = info[greaterIndex][0];
        info[greaterIndex][0] = tempDigit;

        for (int i = 0; i < pivot; i++) {

            for (int j = i + 1; j < pivot; j++) {

                if (info[i][0] < info[j][0]) {

                    int tempValue = info[i][0];
                    info[i][0] = info[j][0];
                    info[j][0] = tempValue;
                }
            }
        }

        long result = 0;

        for (int i = len - 1; i >= 0; i--) {
            result = result * 10 + info[i][0];
        }

        if (result > Integer.MAX_VALUE) {
            return -1;
        }

        return (int) result;
    }
}