// Write a program where two threads print numbers from 1 to 20 alternately: one prints odd numbers, and the other prints even numbers. Use wait() and notify() for synchronization.
public class P11_OddEvenWaitNotify {
    private int counter = 1;
    private static final int MAX = 20;

    public void printOdd() {
        synchronized (this) {
            while (counter <= MAX) {
                if (counter % 2 == 0) {
                    try { wait(); } catch (InterruptedException e) {}
                }
                if (counter <= MAX) {
                    System.out.println("Odd: " + counter);
                    counter++;
                    notify();
                }
            }
        }
    }

    public void printEven() {
        synchronized (this) {
            while (counter <= MAX) {
                if (counter % 2 != 0) {
                    try { wait(); } catch (InterruptedException e) {}
                }
                if (counter <= MAX) {
                    System.out.println("Even: " + counter);
                    counter++;
                    notify();
                }
            }
        }
    }

    public static void main(String[] args) {
        P11_OddEvenWaitNotify printer = new P11_OddEvenWaitNotify();
        Thread t1 = new Thread(printer::printOdd);
        Thread t2 = new Thread(printer::printEven);
        t1.start();
        t2.start();
    }
}
