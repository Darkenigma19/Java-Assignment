// Write a program where two threads acquire two locks (lock1 and lock2) in opposite order, causing a deadlock. Then, fix the deadlock by using tryLock() with timeout.
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.TimeUnit;

public class P14_DeadlockTryLock {
    public static void main(String[] args) {
        Lock lock1 = new ReentrantLock();
        Lock lock2 = new ReentrantLock();

        Runnable task1 = () -> {
            try {
                if (lock1.tryLock(2, TimeUnit.SECONDS)) {
                    System.out.println("Thread 1 acquired lock 1");
                    Thread.sleep(100);
                    if (lock2.tryLock(2, TimeUnit.SECONDS)) {
                        System.out.println("Thread 1 acquired lock 2");
                        lock2.unlock();
                    } else {
                        System.out.println("Thread 1 could not acquire lock 2 (avoided deadlock)");
                    }
                    lock1.unlock();
                }
            } catch (InterruptedException e) {}
        };

        Runnable task2 = () -> {
            try {
                if (lock2.tryLock(2, TimeUnit.SECONDS)) {
                    System.out.println("Thread 2 acquired lock 2");
                    Thread.sleep(100);
                    if (lock1.tryLock(2, TimeUnit.SECONDS)) {
                        System.out.println("Thread 2 acquired lock 1");
                        lock1.unlock();
                    } else {
                        System.out.println("Thread 2 could not acquire lock 1 (avoided deadlock)");
                    }
                    lock2.unlock();
                }
            } catch (InterruptedException e) {}
        };

        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);
        t1.start(); t2.start();
    }
}
