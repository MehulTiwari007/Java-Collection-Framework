import java.util.TreeMap;

public class TreeMapFirstLast {

    public static void main(String[] args) {

        TreeMap<Integer, String> students = new TreeMap<>();

        students.put(103, "Aman");
        students.put(101, "Mehul");
        students.put(105, "Vikas");
        students.put(102, "Rahul");

        System.out.println("First key: " + students.firstKey());
        System.out.println("Last key: " + students.lastKey());

        System.out.println("First entry: " + students.firstEntry());
        System.out.println("Last entry: " + students.lastEntry());
    }
}