import java.util.LinkedHashSet;

public class LinkedHashSetMethods {

    public static void main(String[] args) {

        LinkedHashSet<String> names = new LinkedHashSet<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        System.out.println(names.contains("Rahul"));
        System.out.println(names.size());

        names.remove("Rahul");

        System.out.println(names);

        names.clear();

        System.out.println(names.isEmpty());
    }
}