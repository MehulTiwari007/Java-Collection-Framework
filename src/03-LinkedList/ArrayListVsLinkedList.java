import java.util.ArrayList;
import java.util.LinkedList;

public class ArrayListVsLinkedList {

    public static void main(String[] args) {

        ArrayList<Integer> arrayList = new ArrayList<>();
        LinkedList<Integer> linkedList = new LinkedList<>();

        for (int i = 1; i <= 5; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        System.out.println("ArrayList: " + arrayList);
        System.out.println("LinkedList: " + linkedList);

        System.out.println("ArrayList get: " + arrayList.get(2));
        System.out.println("LinkedList get: " + linkedList.get(2));
    }
}