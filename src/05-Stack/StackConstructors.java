import java.util.Stack;

public class StackConstructors {

    public static void main(String[] args) {

        Stack<String> stack = new Stack<>();

        stack.push("Java");
        stack.push("Spring");

        Stack<String> copy = new Stack<>();
        copy.addAll(stack);

        System.out.println("Stack: " + stack);
        System.out.println("Copy: " + copy);
    }
}