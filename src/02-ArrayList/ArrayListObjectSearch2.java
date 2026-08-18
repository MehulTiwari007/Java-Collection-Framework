import java.util.ArrayList;

public class ArrayListObjectSearch2 {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Mehul", 22));
        students.add(new Student("Rahul", 21));
        students.add(new Student("Aman", 23));

        Student student = new Student("Mehul", 22);

        System.out.println(students.contains(student));
        System.out.println(students.remove(student));

        System.out.println(students);
    }
}