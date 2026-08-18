import java.util.ArrayList;

public class ArrayListAddGet {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        System.out.println(names);

        System.out.println(names.get(0));
        System.out.println(names.get(1));

        names.add(1, "Vikas");

        System.out.println(names);
    }
}