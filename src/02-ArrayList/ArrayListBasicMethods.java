import java.util.ArrayList;

public class ArrayListBasicMethods {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        System.out.println(names.isEmpty());

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        System.out.println(names);
        System.out.println(names.size());

        names.remove("Rahul");

        System.out.println(names);
        System.out.println(names.size());

        names.clear();

        System.out.println(names);
        System.out.println(names.isEmpty());
    }
}