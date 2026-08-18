import java.util.Comparator;
import java.util.TreeSet;

class StudentLambda {

    String name;
    int age;

    StudentLambda(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return name + " - " + age;
    }
}

public class TreeSetLambdaComparator {

    public static void main(String[] args) {

        TreeSet<StudentLambda> students =
                new TreeSet<>((s1, s2) -> s1.age - s2.age);

        students.add(new StudentLambda("Mehul", 22));
        students.add(new StudentLambda("Rahul", 20));
        students.add(new StudentLambda("Aman", 23));
        students.add(new StudentLambda("Vikas", 21));

        for (StudentLambda student : students) {
            System.out.println(student);
        }
    }
}