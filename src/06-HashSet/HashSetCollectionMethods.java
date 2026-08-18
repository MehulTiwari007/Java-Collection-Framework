import java.util.HashSet;

public class HashSetCollectionMethods {

    public static void main(String[] args) {

        HashSet<String> first = new HashSet<>();

        first.add("Java");
        first.add("Spring");
        first.add("SQL");

        HashSet<String> second = new HashSet<>();

        second.add("Spring");
        second.add("Hibernate");
        second.add("SQL");

        HashSet<String> copy = new HashSet<>(first);

        copy.addAll(second);
        System.out.println("After addAll: " + copy);

        System.out.println("Contains all: " + first.containsAll(second));

        copy = new HashSet<>(first);
        copy.removeAll(second);
        System.out.println("After removeAll: " + copy);

        copy = new HashSet<>(first);
        copy.retainAll(second);
        System.out.println("After retainAll: " + copy);
    }
}