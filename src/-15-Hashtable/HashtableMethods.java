import java.util.Hashtable;

public class HashtableMethods {

    public static void main(String[] args) {

        Hashtable<Integer, String> students = new Hashtable<>();

        students.put(101, "Mehul");
        students.put(102, "Rahul");
        students.put(103, "Aman");

        System.out.println(students.get(101));
        System.out.println(students.containsKey(102));
        System.out.println(students.containsValue("Aman"));
        System.out.println(students.size());

        students.remove(102);

        System.out.println(students);
    }
}