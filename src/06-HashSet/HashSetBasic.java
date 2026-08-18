import java.util.HashSet;

public class HashSetBasic {

    public static void main(String[] args) {

        HashSet<String> names = new HashSet<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        System.out.println(names);
        System.out.println(names.size());
    }
}