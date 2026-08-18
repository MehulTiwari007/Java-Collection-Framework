import java.util.HashSet;
import java.util.Iterator;

public class HashSetIteration {

    public static void main(String[] args) {

        HashSet<String> names = new HashSet<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        for (String name : names) {
            System.out.println(name);
        }

        System.out.println();

        Iterator<String> iterator = names.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}