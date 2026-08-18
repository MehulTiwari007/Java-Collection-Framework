import java.util.HashSet;
import java.util.LinkedHashSet;

public class HashSetVsLinkedHashSet {

    public static void main(String[] args) {

        HashSet<Integer> hashSet = new HashSet<>();
        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<>();

        hashSet.add(50);
        hashSet.add(10);
        hashSet.add(40);
        hashSet.add(20);
        hashSet.add(30);

        linkedHashSet.add(50);
        linkedHashSet.add(10);
        linkedHashSet.add(40);
        linkedHashSet.add(20);
        linkedHashSet.add(30);

        System.out.println("HashSet: " + hashSet);
        System.out.println("LinkedHashSet: " + linkedHashSet);
    }
}