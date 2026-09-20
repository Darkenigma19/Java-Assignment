// Write a program that uses the Date and Calendar classes to display the current date and time.
import java.util.Date;
import java.util.Calendar;

public class P26_DateCalendarDemo {
    public static void main(String[] args) {
        Date date = new Date();
        System.out.println("Current Date using Date class: " + date);

        Calendar calendar = Calendar.getInstance();
        System.out.println("Current Date and Time using Calendar class:");
        System.out.println("Year: " + calendar.get(Calendar.YEAR));
        System.out.println("Month: " + (calendar.get(Calendar.MONTH) + 1)); // 0-based
        System.out.println("Day: " + calendar.get(Calendar.DAY_OF_MONTH));
        System.out.println("Hour: " + calendar.get(Calendar.HOUR_OF_DAY));
        System.out.println("Minute: " + calendar.get(Calendar.MINUTE));
        System.out.println("Second: " + calendar.get(Calendar.SECOND));
    }
}
