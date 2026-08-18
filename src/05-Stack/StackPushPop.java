import java.util.Stack;

public class StackPushPop {

    public static void main(String[] args) {

        Stack<String> stack = new Stack<>();

        stack.push("Java");
        stack.push("Spring");
        stack.push("SQL");

        System.out.println(stack);

        String value = stack.pop();

        System.out.println("Removed: " + value);
        System.out.println(stack);
    }
}