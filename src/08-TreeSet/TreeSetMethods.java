import java.util.TreeSet;

public class TreeSetMethods {

    public static void main(String[] args) {

        TreeSet<Integer> numbers = new TreeSet<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        System.out.println(numbers.contains(20));
        System.out.println(numbers.size());

        numbers.remove(30);

        System.out.println(numbers);

        numbers.clear();

        System.out.println(numbers.isEmpty());
    }
}