// Create a thread by extending the Thread class that prints even numbers from 2 to 20 with a 500ms delay between each number.
public class P01_ThreadExtends extends Thread {
    public void run() {
        for (int i = 2; i <= 20; i += 2) {
            System.out.println(i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        P01_ThreadExtends thread = new P01_ThreadExtends();
        thread.start();
    }
}
