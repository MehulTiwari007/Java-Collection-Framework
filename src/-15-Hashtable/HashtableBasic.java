import java.util.Hashtable;

public class HashtableBasic {

    public static void main(String[] args) {

        Hashtable<Integer, String> students = new Hashtable<>();

        students.put(101, "Mehul");
        students.put(102, "Rahul");
        students.put(103, "Aman");

        System.out.println(students);
    }
}