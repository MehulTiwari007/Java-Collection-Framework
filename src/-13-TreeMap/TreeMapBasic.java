import java.util.TreeMap;

public class TreeMapBasic {

    public static void main(String[] args) {

        TreeMap<Integer, String> students = new TreeMap<>();

        students.put(103, "Aman");
        students.put(101, "Mehul");
        students.put(102, "Rahul");

        System.out.println(students);
    }
}