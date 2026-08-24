// 10. Demonstrate the use of throw and throws keywords in a program that calculates the factorial of a number. Throw an exception if the input number is negative.
public class P10_FactorialExceptionDemo {
    public static int calculateFactorial(int n) throws IllegalArgumentException {
        if (n < 0) {
            throw new IllegalArgumentException("Number must be non-negative");
        }
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static void main(String[] args) {
        try {
            System.out.println(calculateFactorial(-5));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.println(calculateFactorial(5));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
