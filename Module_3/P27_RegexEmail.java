// Create a program that uses the Pattern and Matcher classes from the java.util.regex package to check if a given string is a valid email address.
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class P27_RegexEmail {
    public static void main(String[] args) {
        String email = "test.user@example.com";
        String invalidEmail = "test.userexample.com";
        
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        Pattern pattern = Pattern.compile(regex);
        
        Matcher matcher1 = pattern.matcher(email);
        System.out.println(email + " is valid? " + matcher1.matches());
        
        Matcher matcher2 = pattern.matcher(invalidEmail);
        System.out.println(invalidEmail + " is valid? " + matcher2.matches());
    }
}
