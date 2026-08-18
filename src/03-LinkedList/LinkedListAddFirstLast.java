import java.util.LinkedList;

public class LinkedListAddFirstLast {

    public static void main(String[] args) {

        LinkedList<String> names = new LinkedList<>();

        names.add("Rahul");
        names.add("Aman");

        names.addFirst("Mehul");
        names.addLast("Vikas");

        System.out.println(names);
    }
}