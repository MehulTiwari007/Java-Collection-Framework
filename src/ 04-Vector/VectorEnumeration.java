import java.util.Enumeration;
import java.util.Vector;

public class VectorEnumeration {

    public static void main(String[] args) {

        Vector<String> names = new Vector<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        Enumeration<String> enumeration = names.elements();

        while (enumeration.hasMoreElements()) {
            System.out.println(enumeration.nextElement());
        }
    }
}