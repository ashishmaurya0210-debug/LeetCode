class FizzBuzz {
    private int n;
    private int num = 1;

    public FizzBuzz(int n) {
        this.n = n;
    }

    public synchronized void fizz(Runnable printFizz) throws InterruptedException {
        while (num <= n) {

            while (num <= n && !(num % 3 == 0 && num % 5 != 0)) {
                wait();
            }

            if (num <= n) {
                printFizz.run();
                num++;
                notifyAll();
            }
        }
    }

    public synchronized void buzz(Runnable printBuzz) throws InterruptedException {
        while (num <= n) {

            while (num <= n && !(num % 5 == 0 && num % 3 != 0)) {
                wait();
            }

            if (num <= n) {
                printBuzz.run();
                num++;
                notifyAll();
            }
        }
    }

    public synchronized void fizzbuzz(Runnable printFizzBuzz) throws InterruptedException {
        while (num <= n) {

            while (num <= n && !(num % 3 == 0 && num % 5 == 0)) {
                wait();
            }

            if (num <= n) {
                printFizzBuzz.run();
                num++;
                notifyAll();
            }
        }
    }

    public synchronized void number(IntConsumer printNumber) throws InterruptedException {
        while (num <= n) {

            while (num <= n && (num % 3 == 0 || num % 5 == 0)) {
                wait();
            }

            if (num <= n) {
                printNumber.accept(num);
                num++;
                notifyAll();
            }
        }
    }
}