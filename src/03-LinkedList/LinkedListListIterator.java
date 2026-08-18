import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedListListIterator {

    public static void main(String[] args) {

        LinkedList<String> names = new LinkedList<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        ListIterator<String> iterator = names.listIterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        System.out.println();

        while (iterator.hasPrevious()) {
            System.out.println(iterator.previous());
        }
    }
}