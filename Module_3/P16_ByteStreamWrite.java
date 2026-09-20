// Create a program that writes a string into a file using the FileOutputStream. Ensure that the program writes the string "Java I/O Streams Example" to a file named output.txt.
import java.io.FileOutputStream;
import java.io.IOException;

public class P16_ByteStreamWrite {
    public static void main(String[] args) {
        String text = "Java I/O Streams Example";
        try (FileOutputStream fos = new FileOutputStream("output.txt")) {
            byte[] bytes = text.getBytes();
            fos.write(bytes);
            System.out.println("Successfully written to output.txt");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
