// Create a program that uses the RandomAccessFile class to read and write to specific positions within a file. The program should write some data at the beginning of the file, then overwrite part of it later.
import java.io.RandomAccessFile;
import java.io.IOException;

public class P24_RandomAccessFileDemo {
    public static void main(String[] args) {
        try (RandomAccessFile raf = new RandomAccessFile("random_access.txt", "rw")) {
            raf.writeBytes("Hello World!");
            
            // Move pointer to beginning and read
            raf.seek(0);
            byte[] bytes = new byte[12];
            raf.read(bytes);
            System.out.println("Read: " + new String(bytes));
            
            // Overwrite part of it (replace "World" with "Java!")
            raf.seek(6);
            raf.writeBytes("Java!");
            
            raf.seek(0);
            raf.read(bytes);
            System.out.println("Read after overwrite: " + new String(bytes));
            
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
