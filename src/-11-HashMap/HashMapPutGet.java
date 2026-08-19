import java.util.HashMap;

public class HashMapPutGet {

    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Mehul");
        students.put(102, "Rahul");

        System.out.println(students.get(101));
        System.out.println(students.get(102));

        students.put(101, "Rohit");

        System.out.println(students.get(101));
    }
}