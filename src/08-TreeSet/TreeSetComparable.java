import java.util.TreeSet;

class Student implements Comparable<Student> {

    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public int compareTo(Student student) {
        return this.age - student.age;
    }

    @Override
    public String toString() {
        return name + " - " + age;
    }
}

public class TreeSetComparable {

    public static void main(String[] args) {

        TreeSet<Student> students = new TreeSet<>();

        students.add(new Student("Mehul", 22));
        students.add(new Student("Rahul", 20));
        students.add(new Student("Aman", 23));
        students.add(new Student("Vikas", 21));

        for (Student student : students) {
            System.out.println(student);
        }
    }
}