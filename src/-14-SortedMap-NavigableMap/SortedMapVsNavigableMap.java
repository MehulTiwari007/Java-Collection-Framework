import java.util.NavigableMap;
import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapVsNavigableMap {

    public static void main(String[] args) {

        SortedMap<Integer, String> sortedMap = new TreeMap<>();
        NavigableMap<Integer, String> navigableMap = new TreeMap<>();

        sortedMap.put(10, "A");
        sortedMap.put(20, "B");
        sortedMap.put(30, "C");

        navigableMap.put(10, "A");
        navigableMap.put(20, "B");
        navigableMap.put(30, "C");

        System.out.println("SortedMap: " + sortedMap);
        System.out.println("NavigableMap: " + navigableMap);

        System.out.println("Higher key: "
                + navigableMap.higherKey(20));
    }
}