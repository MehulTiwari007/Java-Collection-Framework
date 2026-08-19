import java.util.HashMap;

public class HashMapKeySet {

    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Mehul");
        students.put(102, "Rahul");
        students.put(103, "Aman");

        for (Integer key : students.keySet()) {
            System.out.println(key);
        }
    }
}