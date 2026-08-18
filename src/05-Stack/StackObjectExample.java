import java.util.Stack;

public class StackObjectExample {

    public static void main(String[] args) {

        Stack<Student> students = new Stack<>();

        students.push(new Student("Mehul", 22));
        students.push(new Student("Rahul", 21));
        students.push(new Student("Aman", 23));

        System.out.println(students);

        System.out.println("Top student: " + students.peek());
    }
}