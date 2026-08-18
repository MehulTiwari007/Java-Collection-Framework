import java.util.ArrayList;

public class ArrayListConstructors {

    public static void main(String[] args) {

        ArrayList<String> list1 = new ArrayList<>();

        ArrayList<String> list2 = new ArrayList<>(20);

        ArrayList<String> list3 = new ArrayList<>(list1);

        list1.add("Java");
        list1.add("Spring");

        System.out.println("List 1: " + list1);
        System.out.println("List 2: " + list2);
        System.out.println("List 3: " + list3);
    }
}