import java.util.ArrayList;
import java.util.ListIterator;

public class ListIteratorModification {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        ListIterator<String> itr = names.listIterator();

        while (itr.hasNext()) {

            String name = itr.next();

            if (name.equals("Rahul")) {
                itr.set("Rohit");
            }
        }

        System.out.println(names);

        itr = names.listIterator();

        while (itr.hasNext()) {

            String name = itr.next();

            if (name.equals("Aman")) {
                itr.add("Vikas");
            }
        }

        System.out.println(names);

        itr = names.listIterator();

        while (itr.hasNext()) {

            String name = itr.next();

            if (name.equals("Mehul")) {
                itr.remove();
            }
        }

        System.out.println(names);
    }
}