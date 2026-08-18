import java.util.ArrayList;

public class ArrayListBasic {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        System.out.println(names);
        System.out.println(names.size());
    }
}