import java.util.Vector;

public class VectorConstructors {

    public static void main(String[] args) {

        Vector<String> list1 = new Vector<>();

        Vector<String> list2 = new Vector<>(10);

        Vector<String> list3 = new Vector<>(10, 5);

        list1.add("Java");
        list1.add("Spring");

        Vector<String> list4 = new Vector<>(list1);

        System.out.println("List 1: " + list1);
        System.out.println("List 2: " + list2);
        System.out.println("List 3: " + list3);
        System.out.println("List 4: " + list4);
    }
}