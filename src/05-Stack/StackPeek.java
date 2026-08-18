import java.util.Stack;

public class StackPeek {

    public static void main(String[] args) {

        Stack<String> stack = new Stack<>();

        stack.push("Java");
        stack.push("Spring");
        stack.push("SQL");

        System.out.println("Top element: " + stack.peek());
        System.out.println("Stack: " + stack);
    }
}