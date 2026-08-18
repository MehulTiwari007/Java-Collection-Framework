import java.util.ArrayList;

public class ArrayListObjectExample {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Mehul", 22));
        students.add(new Student("Rahul", 21));
        students.add(new Student("Aman", 23));

        for (Student student : students) {
            System.out.println(student);
        }
    }
}