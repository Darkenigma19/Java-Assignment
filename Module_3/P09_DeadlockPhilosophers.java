// Simulate a simple Dining Philosophers problem where two philosophers try to pick up chopsticks (resources) and create a deadlock situation.
public class P09_DeadlockPhilosophers {
    public static void main(String[] args) {
        Object chopstick1 = new Object();
        Object chopstick2 = new Object();

        Thread p1 = new Thread(() -> {
            synchronized (chopstick1) {
                System.out.println("Philosopher 1 picked up chopstick 1");
                try { Thread.sleep(100); } catch (Exception e) {}
                System.out.println("Philosopher 1 waiting for chopstick 2...");
                synchronized (chopstick2) {
                    System.out.println("Philosopher 1 picked up chopstick 2");
                }
            }
        });

        Thread p2 = new Thread(() -> {
            synchronized (chopstick2) {
                System.out.println("Philosopher 2 picked up chopstick 2");
                try { Thread.sleep(100); } catch (Exception e) {}
                System.out.println("Philosopher 2 waiting for chopstick 1...");
                synchronized (chopstick1) {
                    System.out.println("Philosopher 2 picked up chopstick 1");
                }
            }
        });

        p1.start();
        p2.start();
    }
}
