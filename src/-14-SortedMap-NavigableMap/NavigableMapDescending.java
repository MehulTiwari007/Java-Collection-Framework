import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapDescending {

    public static void main(String[] args) {

        NavigableMap<Integer, String> students = new TreeMap<>();

        students.put(10, "A");
        students.put(20, "B");
        students.put(30, "C");
        students.put(40, "D");

        System.out.println("Ascending: " + students);
        System.out.println("Descending: " + students.descendingMap());

        System.out.println("Descending key set: "
                + students.descendingKeySet());
    }
}