import java.util.ArrayList;

public class ArrayListSize {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>(10);

        System.out.println("Size: " + names.size());

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        System.out.println("Size: " + names.size());

        names.add("Vikas");
        names.add("Rohit");

        System.out.println("Size: " + names.size());
    }
}