// 6. Implement a method reference in a program to find the square of a number using a static method.
import java.util.function.Function;

public class P06_MethodReferenceDemo {
    public static int square(int num) {
        return num * num;
    }

    public static void main(String[] args) {
        Function<Integer, Integer> squareFunction = P06_MethodReferenceDemo::square;
        System.out.println(squareFunction.apply(5));
    }
}
