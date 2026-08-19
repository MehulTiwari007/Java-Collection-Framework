import java.util.HashMap;

public class HashMapNull {

    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(null, "Unknown");
        students.put(101, null);
        students.put(102, "Rahul");

        System.out.println(students);
        System.out.println(students.get(null));
        System.out.println(students.get(101));
    }
}