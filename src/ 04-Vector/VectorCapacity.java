import java.util.Vector;

public class VectorCapacity {

    public static void main(String[] args) {

        Vector<String> names = new Vector<>(3);

        System.out.println("Size: " + names.size());
        System.out.println("Capacity: " + names.capacity());

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        System.out.println("Size: " + names.size());
        System.out.println("Capacity: " + names.capacity());

        names.add("Vikas");

        System.out.println("Size: " + names.size());
        System.out.println("Capacity: " + names.capacity());
    }
}