import java.util.HashSet;
import java.util.TreeSet;

public class TreeSetVsHashSet {

    public static void main(String[] args) {

        HashSet<Integer> hashSet = new HashSet<>();
        TreeSet<Integer> treeSet = new TreeSet<>();

        hashSet.add(50);
        hashSet.add(10);
        hashSet.add(30);
        hashSet.add(20);
        hashSet.add(40);

        treeSet.add(50);
        treeSet.add(10);
        treeSet.add(30);
        treeSet.add(20);
        treeSet.add(40);

        System.out.println("HashSet: " + hashSet);
        System.out.println("TreeSet: " + treeSet);
    }
}