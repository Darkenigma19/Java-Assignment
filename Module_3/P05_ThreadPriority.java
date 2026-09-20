// Write a Java program that creates three threads: "Worker-1", "Worker-2", and "Worker-3". Assign different priorities and print messages from each thread showing their execution order.
public class P05_ThreadPriority extends Thread {
    public P05_ThreadPriority(String name) {
        super(name);
    }

    public void run() {
        System.out.println(getName() + " with priority " + getPriority() + " is executing.");
    }

    public static void main(String[] args) {
        P05_ThreadPriority t1 = new P05_ThreadPriority("Worker-1");
        P05_ThreadPriority t2 = new P05_ThreadPriority("Worker-2");
        P05_ThreadPriority t3 = new P05_ThreadPriority("Worker-3");

        t1.setPriority(Thread.MIN_PRIORITY); // 1
        t2.setPriority(Thread.NORM_PRIORITY); // 5
        t3.setPriority(Thread.MAX_PRIORITY); // 10

        t1.start();
        t2.start();
        t3.start();
    }
}
