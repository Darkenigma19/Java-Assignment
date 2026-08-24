// 4. Define a functional interface Calculator with a method int compute(int a, int b). Use a lambda expression to provide implementation for addition, subtraction, and multiplication.
@FunctionalInterface
interface Calculator {
    int compute(int a, int b);
}

public class P04_CalculatorDemo {
    public static void main(String[] args) {
        Calculator add = (a, b) -> a + b;
        Calculator subtract = (a, b) -> a - b;
        Calculator multiply = (a, b) -> a * b;

        System.out.println(add.compute(10, 5));
        System.out.println(subtract.compute(10, 5));
        System.out.println(multiply.compute(10, 5));
    }
}
