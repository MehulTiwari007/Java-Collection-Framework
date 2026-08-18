import java.util.LinkedList;

public class LinkedListIndexOperations {

    public static void main(String[] args) {

        LinkedList<String> names = new LinkedList<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        names.add(1, "Vikas");

        System.out.println(names);

        names.remove(2);

        System.out.println(names);
    }
}