// Create a program that copies the contents of one file to another using byte streams (FileInputStream and FileOutputStream).
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class P22_FileCopy {
    public static void main(String[] args) {
        try (FileInputStream fis = new FileInputStream("output.txt");
             FileOutputStream fos = new FileOutputStream("output_copy.txt")) {
            int data;
            while ((data = fis.read()) != -1) {
                fos.write(data);
            }
            System.out.println("File copied successfully.");
        } catch (IOException e) {
            System.out.println("Error copying file: " + e.getMessage());
        }
    }
}
