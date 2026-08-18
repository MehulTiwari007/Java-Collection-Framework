import java.util.ArrayList;

public class ArrayListUpdateRemove {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");
        names.add("Vikas");

        System.out.println(names);

        names.set(1, "Rohit");
        System.out.println(names);

        names.remove(2);
        System.out.println(names);

        System.out.println(names.contains("Mehul"));
        System.out.println(names.contains("Aman"));
    }
}