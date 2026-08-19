import java.util.TreeMap;

public class TreeMapNavigation {

    public static void main(String[] args) {

        TreeMap<Integer, String> students = new TreeMap<>();

        students.put(10, "A");
        students.put(20, "B");
        students.put(30, "C");
        students.put(40, "D");
        students.put(50, "E");

        System.out.println("Lower than 30: " + students.lowerKey(30));
        System.out.println("Floor of 30: " + students.floorKey(30));

        System.out.println("Higher than 30: " + students.higherKey(30));
        System.out.println("Ceiling of 35: " + students.ceilingKey(35));

        System.out.println("Lower entry: " + students.lowerEntry(30));
        System.out.println("Higher entry: " + students.higherEntry(30));
    }
}