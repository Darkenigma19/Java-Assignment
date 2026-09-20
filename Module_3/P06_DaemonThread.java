// Write a Java program where a daemon thread continuously writes "Auto-Save in progress..." every 3 seconds, while the main thread performs a file processing task.
public class P06_DaemonThread {
    public static void main(String[] args) {
        Thread daemon = new Thread(() -> {
            while (true) {
                System.out.println("Auto-Save in progress...");
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                }
            }
        });
        daemon.setDaemon(true);
        daemon.start();

        System.out.println("Main thread is processing file...");
        try {
            Thread.sleep(10000); // Simulate 10 seconds of processing
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("File processing completed. Main thread ending.");
    }
}
