class Solution {
    public boolean checkDivisibility(int n) {
        int num = n;
        int sum = 0;
        long product = 1;

        while(n > 0) {
            int digit = n % 10;
            n = n/10;

            sum = sum + digit;
            product = product * digit;
        }

        long totalSum = (long)sum + product;

        if(num % totalSum == 0) {
            return true;
        }
        return false;
    }
}