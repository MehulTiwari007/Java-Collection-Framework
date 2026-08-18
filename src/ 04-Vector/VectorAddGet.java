import java.util.Vector;

public class VectorAddGet {

    public static void main(String[] args) {

        Vector<String> names = new Vector<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        names.add(1, "Vikas");

        System.out.println(names);

        System.out.println(names.get(0));
        System.out.println(names.get(2));
    }
}