import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapBasic {

    public static void main(String[] args) {

        NavigableMap<Integer, String> students = new TreeMap<>();

        students.put(10, "A");
        students.put(20, "B");
        students.put(30, "C");
        students.put(40, "D");

        System.out.println(students);
        System.out.println("First entry: " + students.firstEntry());
        System.out.println("Last entry: " + students.lastEntry());
    }
}