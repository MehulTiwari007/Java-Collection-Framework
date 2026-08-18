import java.util.LinkedHashSet;

public class LinkedHashSetDuplicates {

    public static void main(String[] args) {

        LinkedHashSet<String> names = new LinkedHashSet<>();

        names.add("Java");
        names.add("Spring");
        names.add("Java");
        names.add("SQL");
        names.add("Spring");

        System.out.println(names);
        System.out.println("Size: " + names.size());
    }
}