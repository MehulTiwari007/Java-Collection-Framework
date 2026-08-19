import java.util.HashMap;

public class HashMapMethods {

    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Mehul");
        students.put(102, "Rahul");
        students.put(103, "Aman");

        System.out.println(students.size());
        System.out.println(students.containsKey(101));
        System.out.println(students.containsValue("Rahul"));

        students.remove(102);

        System.out.println(students);

        students.clear();

        System.out.println(students.isEmpty());
    }
}