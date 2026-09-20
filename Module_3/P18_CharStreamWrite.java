// Write a program that writes a string to a file using the FileWriter class. The string should be written to a file named example.txt.
import java.io.FileWriter;
import java.io.IOException;

public class P18_CharStreamWrite {
    public static void main(String[] args) {
        String text = "Hello from FileWriter!";
        try (FileWriter fw = new FileWriter("example.txt")) {
            fw.write(text);
            System.out.println("Successfully written to example.txt");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
