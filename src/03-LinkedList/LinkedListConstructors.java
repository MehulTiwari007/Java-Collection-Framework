import java.util.ArrayList;
import java.util.LinkedList;

public class LinkedListConstructors {

    public static void main(String[] args) {

        LinkedList<String> list1 = new LinkedList<>();

        list1.add("Java");
        list1.add("Spring");

        ArrayList<String> names = new ArrayList<>();
        names.add("Mehul");
        names.add("Rahul");

        LinkedList<String> list2 = new LinkedList<>(names);

        System.out.println("List 1: " + list1);
        System.out.println("List 2: " + list2);
    }
}