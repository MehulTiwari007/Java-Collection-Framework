import java.util.Hashtable;

public class HashtableNull {

    public static void main(String[] args) {

        Hashtable<Integer, String> students = new Hashtable<>();

        students.put(101, "Mehul");
        students.put(102, "Rahul");

        System.out.println(students);

        // Hashtable does not allow null keys or null values.
    }
}