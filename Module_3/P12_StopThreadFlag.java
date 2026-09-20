// Write a program that simulates a file download in a thread (printing "Downloading chunk X"). Allow the download to stop gracefully when a stop flag is set to false.
class DownloadThread extends Thread {
    private volatile boolean running = true;

    public void stopDownload() {
        running = false;
    }

    public void run() {
        int chunk = 1;
        while (running) {
            System.out.println("Downloading chunk " + chunk++);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println("Download stopped gracefully.");
    }
}

public class P12_StopThreadFlag {
    public static void main(String[] args) {
        DownloadThread downloader = new DownloadThread();
        downloader.start();

        try {
            Thread.sleep(3000); // Let it download for 3 seconds
        } catch (InterruptedException e) {}

        downloader.stopDownload();
    }
}
