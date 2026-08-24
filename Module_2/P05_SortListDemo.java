// 5. Write a Java program to sort a list of strings in descending order using a lambda expression.
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class P05_SortListDemo {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Orange");
        list.add("Banana");

        Collections.sort(list, (s1, s2) -> s2.compareTo(s1));

        for (String s : list) {
            System.out.println(s);
        }
    }
}
