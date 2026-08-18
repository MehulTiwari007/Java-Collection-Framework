import java.util.LinkedList;

public class LinkedListQueueDeque {

    public static void main(String[] args) {

        LinkedList<String> names = new LinkedList<>();

        names.addFirst("Rahul");
        names.addLast("Aman");

        names.addFirst("Mehul");
        names.addLast("Vikas");

        System.out.println(names);

        System.out.println(names.removeFirst());
        System.out.println(names.removeLast());

        System.out.println(names);
    }
}