import java.util.HashMap;

public class HashMapDuplicates {

    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Mehul");
        students.put(102, "Rahul");
        students.put(101, "Aman");

        System.out.println(students);
        System.out.println("Size: " + students.size());
    }
}