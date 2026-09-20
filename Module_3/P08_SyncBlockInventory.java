// Create an inventory management program where multiple threads decrease the stock count of a product. Use a synchronized block to ensure stock updates are thread-safe.
class Inventory {
    private int stock = 10;

    public void decreaseStock(String name, int amount) {
        synchronized (this) {
            if (stock >= amount) {
                System.out.println(name + " reducing stock by " + amount);
                stock -= amount;
                System.out.println("Remaining stock: " + stock);
            } else {
                System.out.println(name + " could not reduce stock. Stock available: " + stock);
            }
        }
    }
}

public class P08_SyncBlockInventory {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();

        Runnable task = () -> {
            inventory.decreaseStock(Thread.currentThread().getName(), 3);
        };

        Thread t1 = new Thread(task, "Thread 1");
        Thread t2 = new Thread(task, "Thread 2");
        Thread t3 = new Thread(task, "Thread 3");
        Thread t4 = new Thread(task, "Thread 4");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
