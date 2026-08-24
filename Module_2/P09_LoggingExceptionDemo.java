// 9. Create a custom exception InvalidAgeException that is thrown when a user's age is less than 18. Handle the exception and log the error to a file using java.util.logging.
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class P09_LoggingExceptionDemo {
    public static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age is less than 18");
        }
    }

    public static void main(String[] args) {
        Logger logger = Logger.getLogger("MyLog");
        try {
            FileHandler fh = new FileHandler("error.log");
            logger.addHandler(fh);
            SimpleFormatter formatter = new SimpleFormatter();
            fh.setFormatter(formatter);

            checkAge(16);
        } catch (InvalidAgeException e) {
            logger.warning(e.getMessage());
        } catch (Exception e) {
            logger.warning(e.getMessage());
        }
    }
}
