import java.util.Comparator;
import java.util.TreeSet;

class StudentComparator {

    String name;
    int age;

    StudentComparator(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return name + " - " + age;
    }
}

public class TreeSetComparator {

    public static void main(String[] args) {

        TreeSet<StudentComparator> students =
                new TreeSet<>(new Comparator<StudentComparator>() {

                    @Override
                    public int compare(StudentComparator s1, StudentComparator s2) {
                        return s1.name.compareTo(s2.name);
                    }
                });

        students.add(new StudentComparator("Mehul", 22));
        students.add(new StudentComparator("Rahul", 20));
        students.add(new StudentComparator("Aman", 23));
        students.add(new StudentComparator("Vikas", 21));

        for (StudentComparator student : students) {
            System.out.println(student);
        }
    }
}