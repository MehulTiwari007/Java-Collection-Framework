import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapMethods {

    public static void main(String[] args) {

        SortedMap<Integer, String> students = new TreeMap<>();

        students.put(10, "Mehul");
        students.put(20, "Rahul");
        students.put(30, "Aman");
        students.put(40, "Vikas");

        System.out.println("First key: " + students.firstKey());
        System.out.println("Last key: " + students.lastKey());

        System.out.println("Head map: " + students.headMap(30));
        System.out.println("Tail map: " + students.tailMap(20));
        System.out.println("Sub map: " + students.subMap(20, 40));
    }
}