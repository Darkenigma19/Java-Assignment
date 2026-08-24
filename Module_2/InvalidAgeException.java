// 8. Create a custom exception InvalidAgeException that is thrown when a user's age is less than 18. Write a program to demonstrate its use.
// 9. Create a custom exception InvalidAgeException that is thrown when a user's age is less than 18. Handle the exception and log the error to a file using java.util.logging.
public class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}
