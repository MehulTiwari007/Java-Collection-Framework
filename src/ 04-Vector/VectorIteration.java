import java.util.Iterator;
import java.util.Vector;

public class VectorIteration {

    public static void main(String[] args) {

        Vector<String> names = new Vector<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        for (int i = 0; i < names.size(); i++) {
            System.out.println(names.get(i));
        }

        System.out.println();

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