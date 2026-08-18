import java.util.Vector;

public class VectorObjectExample {

    public static void main(String[] args) {

        Vector<Student> students = new Vector<>();

        students.add(new Student("Mehul", 22));
        students.add(new Student("Rahul", 21));
        students.add(new Student("Aman", 23));

        for (Student student : students) {
            System.out.println(student);
        }
    }
}