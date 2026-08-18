import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListIteration {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        // Using normal for loop
        for (int i = 0; i < names.size(); i++) {
            System.out.println(names.get(i));
        }

        System.out.println();

        // Using for-each loop
        for (String name : names) {
            System.out.println(name);
        }

        System.out.println();

        // Using Iterator
        Iterator<String> itr = names.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}