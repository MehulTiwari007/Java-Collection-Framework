import java.util.LinkedList;

public class LinkedListObjectExample {

    public static void main(String[] args) {

        LinkedList<Student> students = new LinkedList<>();

        students.add(new Student("Mehul", 22));
        students.add(new Student("Rahul", 21));
        students.add(new Student("Aman", 23));

        for (Student student : students) {
            System.out.println(student);
        }
    }
}