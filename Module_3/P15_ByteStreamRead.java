// Write a program that reads a text file using the FileInputStream and prints the contents to the console.
import java.io.FileInputStream;
import java.io.IOException;

public class P15_ByteStreamRead {
    public static void main(String[] args) {
        try (FileInputStream fis = new FileInputStream("output.txt")) {
            int data;
            while ((data = fis.read()) != -1) {
                System.out.print((char) data);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Error or file not found: " + e.getMessage());
        }
    }
}
