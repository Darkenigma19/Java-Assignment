// Write a program that reads a file using the FileReader class and prints the contents of the file to the console.
import java.io.FileReader;
import java.io.IOException;

public class P17_CharStreamRead {
    public static void main(String[] args) {
        try (FileReader fr = new FileReader("example.txt")) {
            int data;
            while ((data = fr.read()) != -1) {
                System.out.print((char) data);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Error or file not found: " + e.getMessage());
        }
    }
}
