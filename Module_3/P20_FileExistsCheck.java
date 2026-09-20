// Write a program that checks if a file exists in the system. If the file does not exist, create the file using the File class.
import java.io.File;
import java.io.IOException;

public class P20_FileExistsCheck {
    public static void main(String[] args) {
        File file = new File("test_file.txt");
        if (file.exists()) {
            System.out.println("File exists!");
        } else {
            System.out.println("File does not exist. Creating it...");
            try {
                if (file.createNewFile()) {
                    System.out.println("File created successfully.");
                } else {
                    System.out.println("File creation failed.");
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
