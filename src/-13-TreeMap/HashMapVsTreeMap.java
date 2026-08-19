import java.util.HashMap;
import java.util.TreeMap;

public class HashMapVsTreeMap {

    public static void main(String[] args) {

        HashMap<Integer, String> hashMap = new HashMap<>();
        TreeMap<Integer, String> treeMap = new TreeMap<>();

        hashMap.put(30, "C");
        hashMap.put(10, "A");
        hashMap.put(20, "B");

        treeMap.put(30, "C");
        treeMap.put(10, "A");
        treeMap.put(20, "B");

        System.out.println("HashMap: " + hashMap);
        System.out.println("TreeMap: " + treeMap);
    }
}