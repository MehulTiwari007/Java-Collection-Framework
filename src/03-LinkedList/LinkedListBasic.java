import java.util.LinkedList;

public class LinkedListBasic {

    public static void main(String[] args) {

        LinkedList<String> names = new LinkedList<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        System.out.println(names);
        System.out.println(names.size());
    }
}