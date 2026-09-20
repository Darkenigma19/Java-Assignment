// Modify the previous FileReader and FileWriter examples to use BufferedReader and BufferedWriter respectively to read from and write to the file, improving performance.
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class P19_BufferedIO {
    public static void main(String[] args) {
        String text = "Buffered Writer Example Content.";
        String file = "buffered_example.txt";
        
        // Write
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write(text);
            System.out.println("Successfully wrote with BufferedWriter.");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        
        // Read
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("Read: " + line);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
