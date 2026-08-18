import java.util.LinkedHashSet;

public class LinkedHashSetOrder {

    public static void main(String[] args) {

        LinkedHashSet<Integer> numbers = new LinkedHashSet<>();

        numbers.add(50);
        numbers.add(10);
        numbers.add(40);
        numbers.add(20);
        numbers.add(30);

        for (Integer number : numbers) {
            System.out.println(number);
        }
    }
}