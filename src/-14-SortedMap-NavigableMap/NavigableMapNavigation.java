import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapNavigation {

    public static void main(String[] args) {

        NavigableMap<Integer, String> students = new TreeMap<>();

        students.put(10, "A");
        students.put(20, "B");
        students.put(30, "C");
        students.put(40, "D");
        students.put(50, "E");

        System.out.println("Lower: " + students.lowerKey(30));
        System.out.println("Floor: " + students.floorKey(30));
        System.out.println("Ceiling: " + students.ceilingKey(35));
        System.out.println("Higher: " + students.higherKey(30));

        System.out.println("Lower entry: " + students.lowerEntry(30));
        System.out.println("Higher entry: " + students.higherEntry(30));
    }
}