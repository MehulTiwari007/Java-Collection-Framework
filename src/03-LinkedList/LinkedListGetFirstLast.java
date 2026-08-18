import java.util.LinkedList;

public class LinkedListGetFirstLast {

    public static void main(String[] args) {

        LinkedList<String> names = new LinkedList<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        System.out.println(names.getFirst());
        System.out.println(names.getLast());
    }
}