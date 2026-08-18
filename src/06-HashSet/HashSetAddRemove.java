import java.util.HashSet;

public class HashSetAddRemove {

    public static void main(String[] args) {

        HashSet<String> names = new HashSet<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        System.out.println(names);

        names.remove("Rahul");

        System.out.println(names);

        names.add("Vikas");

        System.out.println(names);
    }
}