import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapBasic {

    public static void main(String[] args) {

        SortedMap<Integer, String> students = new TreeMap<>();

        students.put(30, "Aman");
        students.put(10, "Mehul");
        students.put(20, "Rahul");

        System.out.println(students);
    }
}