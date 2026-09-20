// Create a thread by implementing the Runnable interface that takes a string "MULTITHREADING" and prints its characters in reverse order one by one.
public class P02_RunnableReverse implements Runnable {
    public void run() {
        String str = "MULTITHREADING";
        for (int i = str.length() - 1; i >= 0; i--) {
            System.out.print(str.charAt(i));
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Thread thread = new Thread(new P02_RunnableReverse());
        thread.start();
    }
}
