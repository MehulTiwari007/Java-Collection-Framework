import java.util.Comparator;
import java.util.TreeMap;

public class TreeMapCustomComparator {

    public static void main(String[] args) {

        TreeMap<Integer, String> students =
                new TreeMap<>(Comparator.reverseOrder());

        students.put(101, "Mehul");
        students.put(103, "Aman");
        students.put(102, "Rahul");

        System.out.println(students);
    }
}