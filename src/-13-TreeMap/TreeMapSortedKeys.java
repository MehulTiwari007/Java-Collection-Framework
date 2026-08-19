import java.util.TreeMap;

public class TreeMapSortedKeys {

    public static void main(String[] args) {

        TreeMap<String, Integer> marks = new TreeMap<>();

        marks.put("Rahul", 75);
        marks.put("Aman", 82);
        marks.put("Mehul", 90);
        marks.put("Vikas", 68);

        for (String name : marks.keySet()) {
            System.out.println(name + " - " + marks.get(name));
        }
    }
}