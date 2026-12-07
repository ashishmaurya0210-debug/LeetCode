
class Solution {
    public int minimumBuckets(String street) {

        int n = street.length();
        int count = 0;

        char[] arr = street.toCharArray();

        int i, j = 0, k;

        while (j < n) {

            i = j - 1;
            k = j + 1;

            // Skip if current position is empty
            if (arr[j] != 'H') {
                j++;
                continue;
            }

            // Skip if left bucket already serves this house
            if (i >= 0 && arr[i] == 'B') {
                j++;
                continue;
            }

            // Case 1: H . 
            // Place bucket on right
            if (k < n && arr[k] == '.') {
                arr[k] = 'B';
                count++;
            }

            // Case 2: H H
            // Place bucket on left if possible
            else if (i >= 0 && arr[i] == '.') {
                arr[i] = 'B';
                count++;
            }

            // Case 3: No available position
            else {
                return -1;
            }

            j++;
        }

        return count;
    }
}
