import java.util.HashMap;

public class HashMapValues {

    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Mehul");
        students.put(102, "Rahul");
        students.put(103, "Aman");

        for (String value : students.values()) {
            System.out.println(value);
        }
    }
}