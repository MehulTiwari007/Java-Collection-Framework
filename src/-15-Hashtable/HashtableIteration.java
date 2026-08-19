import java.util.Hashtable;
import java.util.Map;

public class HashtableIteration {

    public static void main(String[] args) {

        Hashtable<Integer, String> students = new Hashtable<>();

        students.put(101, "Mehul");
        students.put(102, "Rahul");
        students.put(103, "Aman");

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }
}