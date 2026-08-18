import java.util.Vector;

public class VectorUpdateRemove {

    public static void main(String[] args) {

        Vector<String> names = new Vector<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        names.set(1, "Rohit");

        System.out.println(names);

        names.remove(2);

        System.out.println(names);

        names.remove("Mehul");

        System.out.println(names);
    }
}