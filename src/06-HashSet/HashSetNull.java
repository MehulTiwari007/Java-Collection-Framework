import java.util.HashSet;

public class HashSetNull {

    public static void main(String[] args) {

        HashSet<String> names = new HashSet<>();

        names.add("Java");
        names.add(null);
        names.add("Spring");
        names.add(null);

        System.out.println(names);
        System.out.println("Size: " + names.size());
        System.out.println("Contains null: " + names.contains(null));
    }
}