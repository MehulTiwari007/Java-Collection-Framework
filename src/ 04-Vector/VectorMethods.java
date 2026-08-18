import java.util.Vector;

public class VectorMethods {

    public static void main(String[] args) {

        Vector<String> names = new Vector<>();

        System.out.println(names.isEmpty());

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        System.out.println(names);
        System.out.println(names.size());

        System.out.println(names.contains("Rahul"));
        System.out.println(names.contains("Vikas"));

        names.clear();

        System.out.println(names);
        System.out.println(names.isEmpty());
    }
}