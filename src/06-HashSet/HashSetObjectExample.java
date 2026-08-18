import java.util.HashSet;

public class HashSetObjectExample {

    public static void main(String[] args) {

        HashSet<Student> students = new HashSet<>();

        students.add(new Student("Mehul", 22));
        students.add(new Student("Rahul", 21));
        students.add(new Student("Mehul", 22));

        System.out.println(students);
        System.out.println("Size: " + students.size());
    }
}