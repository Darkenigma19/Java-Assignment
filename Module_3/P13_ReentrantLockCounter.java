// Write a Java program using the ReentrantLock class to create a simple counter that can be safely incremented by multiple threads. Compare the result with the version that does not use a lock.
import java.util.concurrent.locks.ReentrantLock;

class SafeCounter {
    private int count = 0;
    private ReentrantLock lock = new ReentrantLock();

    public void increment() {
        lock.lock();
        try {
            count++;
        } finally {
            lock.unlock();
        }
    }
    public int getCount() { return count; }
}

class UnsafeCounter {
    private int count = 0;
    public void increment() { count++; }
    public int getCount() { return count; }
}

public class P13_ReentrantLockCounter {
    public static void main(String[] args) throws InterruptedException {
        SafeCounter safe = new SafeCounter();
        UnsafeCounter unsafe = new UnsafeCounter();

        Runnable task = () -> {
            for (int i = 0; i < 10000; i++) {
                safe.increment();
                unsafe.increment();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start(); t2.start();
        t1.join(); t2.join();

        System.out.println("Safe Counter (with Lock): " + safe.getCount());
        System.out.println("Unsafe Counter (no Lock): " + unsafe.getCount());
    }
}
