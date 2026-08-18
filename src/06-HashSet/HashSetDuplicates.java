import java.util.HashSet;

public class HashSetDuplicates {

    public static void main(String[] args) {

        HashSet<String> names = new HashSet<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Mehul");
        names.add("Aman");
        names.add("Rahul");

        System.out.println(names);
        System.out.println("Size: " + names.size());
    }
}