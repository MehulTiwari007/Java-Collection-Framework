import java.util.ArrayList;
import java.util.HashSet;

public class HashSetConstructors {

    public static void main(String[] args) {

        HashSet<String> set1 = new HashSet<>();

        HashSet<String> set2 = new HashSet<>(10);

        HashSet<String> set3 = new HashSet<>(10, 0.75f);

        ArrayList<String> names = new ArrayList<>();

        names.add("Mehul");
        names.add("Rahul");
        names.add("Aman");

        HashSet<String> set4 = new HashSet<>(names);

        System.out.println("Set 1: " + set1);
        System.out.println("Set 2: " + set2);
        System.out.println("Set 3: " + set3);
        System.out.println("Set 4: " + set4);
    }
}