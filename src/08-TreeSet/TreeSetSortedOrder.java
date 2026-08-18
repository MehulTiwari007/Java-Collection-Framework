import java.util.TreeSet;

public class TreeSetSortedOrder {

    public static void main(String[] args) {

        TreeSet<String> names = new TreeSet<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");
        names.add("Vikas");

        for (String name : names) {
            System.out.println(name);
        }
    }
}