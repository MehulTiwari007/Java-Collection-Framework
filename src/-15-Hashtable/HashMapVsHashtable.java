import java.util.HashMap;
import java.util.Hashtable;

public class HashMapVsHashtable {

    public static void main(String[] args) {

        HashMap<Integer, String> hashMap = new HashMap<>();
        Hashtable<Integer, String> hashtable = new Hashtable<>();

        hashMap.put(101, "Mehul");
        hashMap.put(102, "Rahul");

        hashtable.put(101, "Mehul");
        hashtable.put(102, "Rahul");

        System.out.println("HashMap: " + hashMap);
        System.out.println("Hashtable: " + hashtable);
    }
}