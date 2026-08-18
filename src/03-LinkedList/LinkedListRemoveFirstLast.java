import java.util.LinkedList;

public class LinkedListRemoveFirstLast {

    public static void main(String[] args) {

        LinkedList<String> names = new LinkedList<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        names.removeFirst();
        names.removeLast();

        System.out.println(names);
    }
}