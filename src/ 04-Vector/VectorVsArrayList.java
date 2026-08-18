import java.util.ArrayList;
import java.util.Vector;

public class VectorVsArrayList {

    public static void main(String[] args) {

        ArrayList<Integer> arrayList = new ArrayList<>();
        Vector<Integer> vector = new Vector<>();

        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(30);

        vector.add(10);
        vector.add(20);
        vector.add(30);

        System.out.println("ArrayList: " + arrayList);
        System.out.println("Vector: " + vector);

        System.out.println("ArrayList size: " + arrayList.size());
        System.out.println("Vector size: " + vector.size());
    }
}