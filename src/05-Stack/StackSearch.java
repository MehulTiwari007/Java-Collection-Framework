import java.util.Stack;

public class StackSearch {

    public static void main(String[] args) {

        Stack<String> stack = new Stack<>();

        stack.push("Java");
        stack.push("Spring");
        stack.push("SQL");

        System.out.println("Position of SQL: " + stack.search("SQL"));
        System.out.println("Position of Java: " + stack.search("Java"));
        System.out.println("Position of Python: " + stack.search("Python"));
    }
}