import java.util.Vector;

public class VectorBasic {

    public static void main(String[] args) {

        Vector<String> names = new Vector<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        System.out.println(names);
        System.out.println(names.size());
    }
}