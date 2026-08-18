import java.util.Comparator;
import java.util.TreeSet;

public class TreeSetDescending {

    public static void main(String[] args) {

        TreeSet<Integer> numbers =
                new TreeSet<>(Comparator.reverseOrder());

        numbers.add(10);
        numbers.add(50);
        numbers.add(30);
        numbers.add(20);
        numbers.add(40);

        System.out.println(numbers);
    }
}