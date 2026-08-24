// 3. Write a program to import classes from java.util and use ArrayList to store and display a list of integers.
import java.util.ArrayList;

public class P03_ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        for (int num : list) {
            System.out.println(num);
        }
    }
}
