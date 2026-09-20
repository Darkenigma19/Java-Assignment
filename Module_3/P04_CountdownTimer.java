// Write a program where one thread prints a countdown from 10 to 1 (1-second delay), while another thread simultaneously prints "Tick..." every half a second.
public class P04_CountdownTimer {
    public static void main(String[] args) {
        Thread countdown = new Thread(() -> {
            for (int i = 10; i >= 1; i--) {
                System.out.println(i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                }
            }
        });

        Thread tick = new Thread(() -> {
            for (int i = 0; i < 20; i++) {
                System.out.println("Tick...");
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                }
            }
        });

        countdown.start();
        tick.start();
    }
}
