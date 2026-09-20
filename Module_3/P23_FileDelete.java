// Write a Java program that deletes a file from the system using the File class.
import java.io.File;

public class P23_FileDelete {
    public static void main(String[] args) {
        File file = new File("test_file.txt");
        if (file.exists()) {
            if (file.delete()) {
                System.out.println("File deleted successfully.");
            } else {
                System.out.println("Failed to delete the file.");
            }
        } else {
            System.out.println("File does not exist.");
        }
    }
}
