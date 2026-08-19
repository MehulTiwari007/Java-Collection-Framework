import java.util.HashMap;

public class HashMapInternalWorking {

    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Mehul");
        students.put(102, "Rahul");
        students.put(103, "Aman");

        System.out.println(students.get(102));
    }
}

//put(key, value)
//      ↓
//hashCode()
//      ↓
//hash
//      ↓
//bucket
//      ↓
//store entry

//get(key)
   //↓
//hashCode()
   //↓
//find bucket
   //↓
//compare keys using equals()
   //↓
           //return value