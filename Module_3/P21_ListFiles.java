// Write a Java program that lists all files in a directory specified by the user. The program should handle exceptions appropriately.
import java.io.File;

public class P21_ListFiles {
    public static void main(String[] args) {
        String path = (args.length > 0) ? args[0] : ".";
        System.out.println("Listing files in: " + path);
        
        File dir = new File(path);
        if (dir.exists() && dir.isDirectory()) {
            File[] files = dir.listFiles();
            if (files != null && files.length > 0) {
                for (File file : files) {
                    System.out.println(file.getName() + (file.isDirectory() ? " (DIR)" : ""));
                }
            } else {
                System.out.println("Directory is empty.");
            }
        } else {
            System.out.println("Invalid directory path.");
        }
    }
}
