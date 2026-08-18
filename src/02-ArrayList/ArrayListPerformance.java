import java.util.ArrayList;

public class ArrayListPerformance {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            numbers.add(i);
        }

        System.out.println("List: " + numbers);

        System.out.println("Get: " + numbers.get(2));

        numbers.set(2, 100);
        System.out.println("After set: " + numbers);

        System.out.println("Contains 4: " + numbers.contains(4));

        numbers.remove(1);
        System.out.println("After remove: " + numbers);
    }
}