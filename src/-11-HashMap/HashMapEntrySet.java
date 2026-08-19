import java.util.HashMap;
import java.util.Map;

public class HashMapEntrySet {

    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Mehul");
        students.put(102, "Rahul");
        students.put(103, "Aman");

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println("Key: " + entry.getKey());
            System.out.println("Value: " + entry.getValue());
        }
    }
}